import React, { useMemo, useState } from 'react';
import { INITIAL_BLOCKS } from '../data/tutorialData.js';
import { exportExecutionToPdf } from '../utils/pdfExporter.js';

const BLOCK_CATALOG = [
  {
    type: 'declaracion',
    label: 'Declarar Variable',
    tag: 'BEAT / TONE / TRACK / LYRICS',
    accent: 'var(--smile-cyan)'
  },
  {
    type: 'asignacion',
    label: 'Asignar / Mezclar',
    tag: ': BLEND / SUBTRACT / STACK / SPLIT',
    accent: 'var(--smile-emerald)'
  },
  {
    type: 'incremento',
    label: 'Incrementar',
    tag: 'ID++ $',
    accent: 'var(--smile-emerald)'
  },
  {
    type: 'impresion',
    label: 'Imprimir en Consola',
    tag: 'queagarroyqueledigo',
    accent: 'var(--smile-lavender)'
  },
  {
    type: 'condicional',
    label: 'Condicional',
    tag: 'siOque / Entons',
    accent: 'var(--smile-gold)'
  },
  {
    type: 'ciclo_for',
    label: 'Ciclo de Compases',
    tag: 'LoopBar',
    accent: 'var(--magenta-glow)'
  }
];

function createBlock(type) {
  const uid = `blk-${Date.now()}-${Math.floor(Math.random() * 10000)}`;
  switch (type) {
    case 'declaracion':
      return { id: uid, type: 'declaracion', dataType: 'BEAT', name: 'nuevaVar', value: '10' };
    case 'asignacion':
      return { id: uid, type: 'asignacion', target: 'bpm', left: 'bpm', op: 'BLEND', right: '5' };
    case 'incremento':
      return { id: uid, type: 'incremento', name: 'bpm' };
    case 'impresion':
      return { id: uid, type: 'impresion', mode: 'text', value: 'Sonando en Anestesia 7' };
    case 'condicional':
      return {
        id: uid,
        type: 'condicional',
        left: 'bpm',
        op: '>',
        right: '100',
        hasElse: false,
        children: [],
        elseChildren: []
      };
    case 'ciclo_for':
      return {
        id: uid,
        type: 'ciclo_for',
        iterator: 'i',
        start: '1',
        op: '<:',
        limit: '4',
        children: []
      };
    default:
      return { id: uid, type: 'impresion', mode: 'text', value: 'Flow' };
  }
}

function formatLyricsLiteral(raw) {
  const trimmed = String(raw ?? '').trim();
  if (trimmed.startsWith('//') && trimmed.endsWith('\\\\')) {
    return trimmed;
  }
  const cleaned = trimmed.replace(/^\/\//, '').replace(/\\\\$/, '');
  return `//${cleaned}\\\\`;
}

function generateAnsFromBlocks(blocks, indentLevel = 0) {
  const indent = '    '.repeat(indentLevel);
  const lines = [];

  for (const blk of blocks) {
    if (blk.type === 'declaracion') {
      const varName = blk.name.trim() || 'var1';
      let formattedVal = String(blk.value ?? '').trim();
      if (blk.dataType === 'LYRICS') {
        formattedVal = formatLyricsLiteral(formattedVal);
      } else if (blk.dataType === 'TRACK') {
        formattedVal = formattedVal === 'OFF' ? 'OFF' : 'ON';
      } else if (!formattedVal) {
        formattedVal = blk.dataType === 'TONE' ? '0.0' : '0';
      }
      lines.push(`${indent}${blk.dataType} ${varName} : ${formattedVal} $`);
    } else if (blk.type === 'asignacion') {
      const target = blk.target.trim() || 'var1';
      const left = blk.left.trim() || '0';
      if (blk.op === 'DIRECT') {
        lines.push(`${indent}${target} : ${left} $`);
      } else {
        const right = blk.right.trim() || '0';
        lines.push(`${indent}${target} : ${left} ${blk.op} ${right} $`);
      }
    } else if (blk.type === 'incremento') {
      const name = blk.name.trim() || 'var1';
      lines.push(`${indent}${name}++ $`);
    } else if (blk.type === 'impresion') {
      const expr =
        blk.mode === 'text'
          ? formatLyricsLiteral(blk.value)
          : String(blk.value ?? '').trim() || '0';
      lines.push(`${indent}queagarroyqueledigo |- ${expr} -| $`);
    } else if (blk.type === 'condicional') {
      const left = blk.left.trim() || '0';
      const right = blk.right.trim() || '0';
      lines.push(`${indent}siOque |- ${left} ${blk.op} ${right} -| [`);
      const inner = generateAnsFromBlocks(blk.children || [], indentLevel + 1);
      if (inner) lines.push(inner);
      if (blk.hasElse) {
        lines.push(`${indent}] Entons [`);
        const elseInner = generateAnsFromBlocks(blk.elseChildren || [], indentLevel + 1);
        if (elseInner) lines.push(elseInner);
      }
      lines.push(`${indent}]`);
    } else if (blk.type === 'ciclo_for') {
      const iter = blk.iterator.trim() || 'i';
      const start = blk.start.trim() || '1';
      const limit = blk.limit.trim() || '4';
      lines.push(
        `${indent}LoopBar |- BEAT ${iter} : ${start} $ ${iter} ${blk.op} ${limit} $ ${iter}++ -| [`
      );
      const inner = generateAnsFromBlocks(blk.children || [], indentLevel + 1);
      if (inner) lines.push(inner);
      lines.push(`${indent}]`);
    }
  }

  return lines.join('\n');
}

function updateBlockTree(list, id, updater) {
  return list.map((item) => {
    if (item.id === id) {
      return updater(item);
    }
    const next = { ...item };
    if (Array.isArray(next.children)) {
      next.children = updateBlockTree(next.children, id, updater);
    }
    if (Array.isArray(next.elseChildren)) {
      next.elseChildren = updateBlockTree(next.elseChildren, id, updater);
    }
    return next;
  });
}

function removeBlockFromTree(list, id) {
  return list
    .filter((item) => item.id !== id)
    .map((item) => {
      const next = { ...item };
      if (Array.isArray(next.children)) {
        next.children = removeBlockFromTree(next.children, id);
      }
      if (Array.isArray(next.elseChildren)) {
        next.elseChildren = removeBlockFromTree(next.elseChildren, id);
      }
      return next;
    });
}

function moveBlockInTree(list, id, direction) {
  const index = list.findIndex((b) => b.id === id);
  if (index !== -1) {
    const targetIndex = index + direction;
    if (targetIndex < 0 || targetIndex >= list.length) return list;
    const copy = [...list];
    const [moved] = copy.splice(index, 1);
    copy.splice(targetIndex, 0, moved);
    return copy;
  }
  return list.map((item) => {
    const next = { ...item };
    if (Array.isArray(next.children)) {
      next.children = moveBlockInTree(next.children, id, direction);
    }
    if (Array.isArray(next.elseChildren)) {
      next.elseChildren = moveBlockInTree(next.elseChildren, id, direction);
    }
    return next;
  });
}

function insertChildBlock(list, parentId, branchKey, newBlock) {
  return list.map((item) => {
    if (item.id === parentId) {
      const currentArr = Array.isArray(item[branchKey]) ? item[branchKey] : [];
      return { ...item, [branchKey]: [...currentArr, newBlock] };
    }
    const next = { ...item };
    if (Array.isArray(next.children)) {
      next.children = insertChildBlock(next.children, parentId, branchKey, newBlock);
    }
    if (Array.isArray(next.elseChildren)) {
      next.elseChildren = insertChildBlock(next.elseChildren, parentId, branchKey, newBlock);
    }
    return next;
  });
}

function BlockCard({
  block,
  onChange,
  onRemove,
  onMove,
  onAddNested,
  onDropNested,
  highlightLine
}) {
  const [nestedType, setNestedType] = useState('impresion');
  const [elseNestedType, setElseNestedType] = useState('impresion');

  const accentMap = {
    declaracion: 'var(--smile-cyan)',
    asignacion: 'var(--smile-emerald)',
    incremento: 'var(--smile-emerald)',
    impresion: 'var(--smile-lavender)',
    condicional: 'var(--smile-gold)',
    ciclo_for: 'var(--magenta-glow)'
  };

  const titleMap = {
    declaracion: 'DECLARAR VARIABLE',
    asignacion: 'ASIGNAR / MEZCLAR',
    incremento: 'INCREMENTO (++)',
    impresion: 'IMPRIMIR (queagarroyqueledigo)',
    condicional: 'CONDICIONAL (siOque)',
    ciclo_for: 'CICLO DE COMPASES (LoopBar)'
  };

  const accent = accentMap[block.type] || 'var(--magenta-glow)';

  return (
    <div className="block-item" style={{ borderLeftColor: accent }}>
      <div className="block-item-header">
        <span className="block-item-title" style={{ color: accent }}>
          {titleMap[block.type]}
        </span>
        <div className="block-item-actions">
          <button
            type="button"
            className="block-icon-btn"
            title="Subir bloque"
            onClick={() => onMove(block.id, -1)}
          >
            ↑
          </button>
          <button
            type="button"
            className="block-icon-btn"
            title="Bajar bloque"
            onClick={() => onMove(block.id, 1)}
          >
            ↓
          </button>
          <button
            type="button"
            className="block-icon-btn block-del-btn"
            title="Eliminar bloque"
            onClick={() => onRemove(block.id)}
          >
            ✕
          </button>
        </div>
      </div>

      {block.type === 'declaracion' && (
        <div className="block-fields">
          <select
            className="block-input"
            value={block.dataType}
            onChange={(e) => {
              const nextType = e.target.value;
              const defaultVal =
                nextType === 'TRACK'
                  ? 'ON'
                  : nextType === 'LYRICS'
                    ? 'Nuevo verso'
                    : nextType === 'TONE'
                      ? '0.5'
                      : '10';
              onChange(block.id, (b) => ({ ...b, dataType: nextType, value: defaultVal }));
            }}
          >
            <option value="BEAT">BEAT (Entero)</option>
            <option value="TONE">TONE (Decimal)</option>
            <option value="TRACK">TRACK (Booleano)</option>
            <option value="LYRICS">LYRICS (Cadena)</option>
          </select>
          <input
            className="block-input"
            value={block.name}
            placeholder="nombreVar"
            onChange={(e) => onChange(block.id, (b) => ({ ...b, name: e.target.value }))}
          />
          <span className="block-op-label">:</span>
          {block.dataType === 'TRACK' ? (
            <select
              className="block-input"
              value={block.value}
              onChange={(e) => onChange(block.id, (b) => ({ ...b, value: e.target.value }))}
            >
              <option value="ON">ON</option>
              <option value="OFF">OFF</option>
            </select>
          ) : (
            <input
              className="block-input"
              value={block.value}
              placeholder={block.dataType === 'LYRICS' ? 'Texto de canción' : 'Valor'}
              onChange={(e) => onChange(block.id, (b) => ({ ...b, value: e.target.value }))}
            />
          )}
        </div>
      )}

      {block.type === 'asignacion' && (
        <div className="block-fields">
          <input
            className="block-input"
            value={block.target}
            placeholder="variable"
            onChange={(e) => onChange(block.id, (b) => ({ ...b, target: e.target.value }))}
          />
          <span className="block-op-label">:</span>
          <input
            className="block-input"
            value={block.left}
            placeholder="operando 1"
            onChange={(e) => onChange(block.id, (b) => ({ ...b, left: e.target.value }))}
          />
          <select
            className="block-input"
            value={block.op}
            onChange={(e) => onChange(block.id, (b) => ({ ...b, op: e.target.value }))}
          >
            <option value="DIRECT">(Valor directo)</option>
            <option value="BLEND">BLEND (+)</option>
            <option value="SUBTRACT">SUBTRACT (-)</option>
            <option value="STACK">STACK (*)</option>
            <option value="SPLIT">SPLIT (/)</option>
          </select>
          {block.op !== 'DIRECT' && (
            <input
              className="block-input"
              value={block.right}
              placeholder="operando 2"
              onChange={(e) => onChange(block.id, (b) => ({ ...b, right: e.target.value }))}
            />
          )}
        </div>
      )}

      {block.type === 'incremento' && (
        <div className="block-fields">
          <input
            className="block-input"
            value={block.name}
            placeholder="variable"
            onChange={(e) => onChange(block.id, (b) => ({ ...b, name: e.target.value }))}
          />
          <span className="block-op-label">++ $</span>
        </div>
      )}

      {block.type === 'impresion' && (
        <div className="block-fields">
          <select
            className="block-input"
            value={block.mode}
            onChange={(e) => onChange(block.id, (b) => ({ ...b, mode: e.target.value }))}
          >
            <option value="text">Texto (LYRICS)</option>
            <option value="expr">Variable / Expresión</option>
          </select>
          <input
            className="block-input"
            value={block.value}
            placeholder={block.mode === 'text' ? 'Mensaje a imprimir' : 'Nombre de variable'}
            onChange={(e) => onChange(block.id, (b) => ({ ...b, value: e.target.value }))}
          />
        </div>
      )}

      {block.type === 'condicional' && (
        <div>
          <div className="block-fields">
            <span className="block-op-label">|-</span>
            <input
              className="block-input"
              value={block.left}
              placeholder="izq"
              onChange={(e) => onChange(block.id, (b) => ({ ...b, left: e.target.value }))}
            />
            <select
              className="block-input"
              value={block.op}
              onChange={(e) => onChange(block.id, (b) => ({ ...b, op: e.target.value }))}
            >
              <option value=">">&gt;</option>
              <option value="<">&lt;</option>
              <option value=">:">&gt;:</option>
              <option value="<:">&lt;:</option>
              <option value="::">::</option>
              <option value="!/">!/</option>
            </select>
            <input
              className="block-input"
              value={block.right}
              placeholder="der"
              onChange={(e) => onChange(block.id, (b) => ({ ...b, right: e.target.value }))}
            />
            <span className="block-op-label">-|</span>
            <label className="block-checkbox">
              <input
                type="checkbox"
                checked={Boolean(block.hasElse)}
                onChange={(e) => onChange(block.id, (b) => ({ ...b, hasElse: e.target.checked }))}
              />
              <span>Incluir Entons</span>
            </label>
          </div>

          <div
            className="block-nested-zone"
            onDragOver={(e) => {
              e.preventDefault();
              e.stopPropagation();
            }}
            onDrop={(e) => {
              e.preventDefault();
              e.stopPropagation();
              const droppedType = e.dataTransfer.getData('text/plain');
              if (droppedType) onDropNested(block.id, 'children', droppedType);
            }}
          >
            <div className="block-nested-header">
              <span>Compás verdadero [ ... ]</span>
              <div className="block-nested-controls">
                <select
                  className="block-mini-select"
                  value={nestedType}
                  onChange={(e) => setNestedType(e.target.value)}
                >
                  {BLOCK_CATALOG.map((c) => (
                    <option key={c.type} value={c.type}>
                      {c.label}
                    </option>
                  ))}
                </select>
                <button
                  type="button"
                  className="btn btn-secondary btn-sm"
                  onClick={() => onAddNested(block.id, 'children', nestedType)}
                >
                  + Insertar
                </button>
              </div>
            </div>

            {(block.children || []).length === 0 ? (
              <div className="block-empty-slot">
                Arrastra un bloque aquí o usa "+ Insertar"
              </div>
            ) : (
              (block.children || []).map((child) => (
                <BlockCard
                  key={child.id}
                  block={child}
                  onChange={onChange}
                  onRemove={onRemove}
                  onMove={onMove}
                  onAddNested={onAddNested}
                  onDropNested={onDropNested}
                  highlightLine={highlightLine}
                />
              ))
            )}
          </div>

          {block.hasElse && (
            <div
              className="block-nested-zone"
              style={{ borderColor: 'rgba(244, 196, 48, 0.4)' }}
              onDragOver={(e) => {
                e.preventDefault();
                e.stopPropagation();
              }}
              onDrop={(e) => {
                e.preventDefault();
                e.stopPropagation();
                const droppedType = e.dataTransfer.getData('text/plain');
                if (droppedType) onDropNested(block.id, 'elseChildren', droppedType);
              }}
            >
              <div className="block-nested-header">
                <span style={{ color: 'var(--smile-gold)' }}>Compás Entons [ ... ]</span>
                <div className="block-nested-controls">
                  <select
                    className="block-mini-select"
                    value={elseNestedType}
                    onChange={(e) => setElseNestedType(e.target.value)}
                  >
                    {BLOCK_CATALOG.map((c) => (
                      <option key={c.type} value={c.type}>
                        {c.label}
                      </option>
                    ))}
                  </select>
                  <button
                    type="button"
                    className="btn btn-secondary btn-sm"
                    onClick={() => onAddNested(block.id, 'elseChildren', elseNestedType)}
                  >
                    + Insertar
                  </button>
                </div>
              </div>

              {(block.elseChildren || []).length === 0 ? (
                <div className="block-empty-slot">
                  Arrastra un bloque para Entons o usa "+ Insertar"
                </div>
              ) : (
                (block.elseChildren || []).map((child) => (
                  <BlockCard
                    key={child.id}
                    block={child}
                    onChange={onChange}
                    onRemove={onRemove}
                    onMove={onMove}
                    onAddNested={onAddNested}
                    onDropNested={onDropNested}
                    highlightLine={highlightLine}
                  />
                ))
              )}
            </div>
          )}
        </div>
      )}

      {block.type === 'ciclo_for' && (
        <div>
          <div className="block-fields">
            <span className="block-op-label">BEAT</span>
            <input
              className="block-input"
              style={{ maxWidth: '90px' }}
              value={block.iterator}
              placeholder="i"
              onChange={(e) => onChange(block.id, (b) => ({ ...b, iterator: e.target.value }))}
            />
            <span className="block-op-label">:</span>
            <input
              className="block-input"
              style={{ maxWidth: '70px' }}
              value={block.start}
              placeholder="1"
              onChange={(e) => onChange(block.id, (b) => ({ ...b, start: e.target.value }))}
            />
            <span className="block-op-label">$ {block.iterator || 'i'}</span>
            <select
              className="block-input"
              style={{ maxWidth: '72px' }}
              value={block.op}
              onChange={(e) => onChange(block.id, (b) => ({ ...b, op: e.target.value }))}
            >
              <option value="<:">&lt;:</option>
              <option value="<">&lt;</option>
              <option value=">:">&gt;:</option>
              <option value=">">&gt;</option>
            </select>
            <input
              className="block-input"
              style={{ maxWidth: '70px' }}
              value={block.limit}
              placeholder="4"
              onChange={(e) => onChange(block.id, (b) => ({ ...b, limit: e.target.value }))}
            />
          </div>

          <div
            className="block-nested-zone"
            style={{ borderColor: 'rgba(255, 61, 139, 0.4)' }}
            onDragOver={(e) => {
              e.preventDefault();
              e.stopPropagation();
            }}
            onDrop={(e) => {
              e.preventDefault();
              e.stopPropagation();
              const droppedType = e.dataTransfer.getData('text/plain');
              if (droppedType) onDropNested(block.id, 'children', droppedType);
            }}
          >
            <div className="block-nested-header">
              <span style={{ color: 'var(--magenta-glow)' }}>Cuerpo del LoopBar [ ... ]</span>
              <div className="block-nested-controls">
                <select
                  className="block-mini-select"
                  value={nestedType}
                  onChange={(e) => setNestedType(e.target.value)}
                >
                  {BLOCK_CATALOG.map((c) => (
                    <option key={c.type} value={c.type}>
                      {c.label}
                    </option>
                  ))}
                </select>
                <button
                  type="button"
                  className="btn btn-secondary btn-sm"
                  onClick={() => onAddNested(block.id, 'children', nestedType)}
                >
                  + Insertar
                </button>
              </div>
            </div>

            {(block.children || []).length === 0 ? (
              <div className="block-empty-slot">
                Arrastra bloques dentro del LoopBar o usa "+ Insertar"
              </div>
            ) : (
              (block.children || []).map((child) => (
                <BlockCard
                  key={child.id}
                  block={child}
                  onChange={onChange}
                  onRemove={onRemove}
                  onMove={onMove}
                  onAddNested={onAddNested}
                  onDropNested={onDropNested}
                  highlightLine={highlightLine}
                />
              ))
            )}
          </div>
        </div>
      )}
    </div>
  );
}

export default function BlockStudio({ apiUrl, onOpenInPlayground, highlightLine }) {
  const [blocks, setBlocks] = useState(INITIAL_BLOCKS);
  const [isRunning, setIsRunning] = useState(false);
  const [result, setResult] = useState({
    executed: false,
    success: true,
    output: '',
    trace: '',
    errors: [],
    parseTree: null
  });

  const generatedCode = useMemo(() => generateAnsFromBlocks(blocks), [blocks]);

  const handleAddRootBlock = (type) => {
    setBlocks((prev) => [...prev, createBlock(type)]);
  };

  const handleChangeBlock = (id, updater) => {
    setBlocks((prev) => updateBlockTree(prev, id, updater));
  };

  const handleRemoveBlock = (id) => {
    setBlocks((prev) => removeBlockFromTree(prev, id));
  };

  const handleMoveBlock = (id, direction) => {
    setBlocks((prev) => moveBlockInTree(prev, id, direction));
  };

  const handleAddNested = (parentId, branchKey, type) => {
    setBlocks((prev) => insertChildBlock(prev, parentId, branchKey, createBlock(type)));
  };

  const handleRunBlocks = async () => {
    setIsRunning(true);
    try {
      const response = await fetch(`${apiUrl}/api/execute`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ code: generatedCode })
      });
      if (!response.ok) {
        throw new Error(`Error HTTP ${response.status} al comunicarse con el servidor Java.`);
      }
      const data = await response.json();
      setResult({
        executed: true,
        success: Boolean(data.success),
        output: data.output || '',
        trace: data.trace || '',
        errors: Array.isArray(data.errors) ? data.errors : [],
        parseTree: data.parseTree || null
      });
    } catch (err) {
      setResult({
        executed: true,
        success: false,
        output: '',
        trace: '',
        errors: [
          {
            type: 'Error de Conexión',
            line: 1,
            column: 0,
            message: `No se pudo conectar con ${apiUrl}. Detalle: ${err.message}`
          }
        ],
        parseTree: null
      });
    } finally {
      setIsRunning(false);
    }
  };

  return (
    <section>
      <div className="editor-toolbar">
        <div className="toolbar-group">
          <button
            className="btn btn-emerald btn-sm"
            onClick={handleRunBlocks}
            disabled={isRunning || !generatedCode.trim()}
          >
            {isRunning ? 'Interpretando...' : '▶ Ejecutar Bloques'}
          </button>
          <button
            className="btn btn-magenta btn-sm"
            onClick={() => onOpenInPlayground(generatedCode)}
            disabled={!generatedCode.trim()}
          >
            Enviar al Playground
          </button>
          <button
            className="btn btn-gold btn-sm"
            onClick={() =>
              exportExecutionToPdf({
                code: generatedCode,
                result,
                sourceLabel: 'Estudio de Bloques .ANS'
              })
            }
            disabled={!generatedCode.trim()}
          >
            Descargar PDF
          </button>
        </div>

        <div className="toolbar-group">
          <button
            className="btn btn-secondary btn-sm"
            onClick={() => {
              setBlocks(INITIAL_BLOCKS);
              setResult({
                executed: false,
                success: true,
                output: '',
                trace: '',
                errors: [],
                parseTree: null
              });
            }}
          >
            Restaurar Preset
          </button>
          <button
            className="btn btn-secondary btn-sm"
            onClick={() => {
              setBlocks([]);
              setResult({
                executed: false,
                success: true,
                output: '',
                trace: '',
                errors: [],
                parseTree: null
              });
            }}
          >
            Vaciar Lienzo
          </button>
        </div>
      </div>

      <div className="blocks-studio-grid">
        <aside className="pane">
          <div className="pane-header">
            <span>Piezas de Gramática</span>
            <span style={{ color: 'var(--smile-gold)', fontSize: '0.75rem' }}>Clic o Arrastra</span>
          </div>
          <div className="blocks-palette-list">
            {BLOCK_CATALOG.map((item) => (
              <button
                key={item.type}
                type="button"
                draggable
                onDragStart={(e) => {
                  e.dataTransfer.setData('text/plain', item.type);
                }}
                onClick={() => handleAddRootBlock(item.type)}
                className="palette-block-btn"
                style={{ borderLeftColor: item.accent }}
              >
                <span className="palette-block-title" style={{ color: item.accent }}>
                  + {item.label}
                </span>
                <span className="palette-block-tag">{item.tag}</span>
              </button>
            ))}
          </div>
        </aside>

        <div
          className="pane"
          onDragOver={(e) => e.preventDefault()}
          onDrop={(e) => {
            e.preventDefault();
            const droppedType = e.dataTransfer.getData('text/plain');
            if (droppedType) handleAddRootBlock(droppedType);
          }}
        >
          <div className="pane-header">
            <span>Mesa de Mezcla por Bloques</span>
            <span style={{ color: 'var(--smile-cyan)', fontFamily: 'var(--font-mono)' }}>
              {blocks.length} {blocks.length === 1 ? 'bloque' : 'bloques'}
            </span>
          </div>
          <div className="blocks-canvas-body">
            {blocks.length === 0 ? (
              <div className="block-empty-slot" style={{ padding: '3rem 1rem' }}>
                Selecciona o arrastra bloques desde la paleta para construir tu programa en
                Anestesia7 (.ANS).
              </div>
            ) : (
              blocks.map((blk) => (
                <BlockCard
                  key={blk.id}
                  block={blk}
                  onChange={handleChangeBlock}
                  onRemove={handleRemoveBlock}
                  onMove={handleMoveBlock}
                  onAddNested={handleAddNested}
                  onDropNested={handleAddNested}
                  highlightLine={highlightLine}
                />
              ))
            )}
          </div>
        </div>

        <div className="blocks-output-column">
          <div className="pane">
            <div className="pane-header">
              <span>Código .ANS Generado</span>
              <span style={{ color: 'var(--magenta-glow)', fontFamily: 'var(--font-mono)' }}>
                Tiempo Real
              </span>
            </div>
            <pre className="code-pre blocks-code-preview">
              {(generatedCode || '!! Agrega bloques para generar código .ANS')
                .split('\n')
                .map((ln, idx) => (
                  <span
                    key={idx}
                    className="code-line-span"
                    dangerouslySetInnerHTML={{ __html: highlightLine(ln) }}
                  />
                ))}
            </pre>
          </div>

          <div className="pane">
            <div className="pane-header">
              <span>Consola de Bloques</span>
              {result.executed && (
                <span className={`status-pill ${result.success ? 'status-ok' : 'status-err'}`}>
                  {result.success ? 'Éxito' : 'Error'}
                </span>
              )}
            </div>
            <div className="console-body" style={{ height: '230px' }}>
              {!result.executed && (
                <div className="muted-placeholder">
                  Presiona "Ejecutar Bloques" para compilar y correr tu secuencia en Java ANTLR4.
                </div>
              )}
              {result.executed && result.errors.length > 0 && (
                <div className="error-list">
                  {result.errors.map((err, idx) => (
                    <div key={idx} className="error-card">
                      <div className="error-badge">
                        {err.type} • Línea {err.line}
                      </div>
                      <div className="error-msg">{err.message}</div>
                    </div>
                  ))}
                </div>
              )}
              {result.executed && (
                <div className="output-text">
                  {result.output
                    ? result.output
                    : result.success
                      ? 'Secuencia ejecutada sin salida impresa.'
                      : ''}
                </div>
              )}
            </div>
          </div>
        </div>
      </div>
    </section>
  );
}