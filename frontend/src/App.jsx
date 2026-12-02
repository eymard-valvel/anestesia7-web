import React, { useMemo, useRef, useState } from 'react';
import BlockStudio from './components/BlockStudio.jsx';
import {
  HERO_SNIPPET,
  INITIAL_CODE,
  PROMO_VIDEO_URL,
  TUTORIAL_LESSONS
} from './data/tutorialData.js';
import { exportExecutionToPdf } from './utils/pdfExporter.js';

const API_URL =
  import.meta.env.VITE_API_URL ||
  (import.meta.env.DEV ? 'http://localhost:8081' : 'https://anestesia7-api.onrender.com');

function getDriveEmbedUrl(url) {
  if (!url) return '';
  const match = url.match(/\/file\/d\/([a-zA-Z0-9_-]+)/);
  if (match && match[1]) {
    return `https://drive.google.com/file/d/${match[1]}/preview`;
  }
  const idParam = url.match(/[?&]id=([a-zA-Z0-9_-]+)/);
  if (idParam && idParam[1]) {
    return `https://drive.google.com/file/d/${idParam[1]}/preview`;
  }
  return url;
}

function AnestesiaEmblem({ size = 40 }) {
  return (
    <svg width={size} height={size} viewBox="0 0 120 120" fill="none">
      <defs>
        <radialGradient id="nebulaGlow" cx="50%" cy="50%" r="50%">
          <stop offset="0%" stopColor="#FF3D8B" stopOpacity="0.95" />
          <stop offset="55%" stopColor="#D91E6A" stopOpacity="0.55" />
          <stop offset="100%" stopColor="#0B0A0F" stopOpacity="0" />
        </radialGradient>
        <mask id="ansStripesMask">
          <rect width="120" height="120" fill="white" />
          <rect x="0" y="64" width="120" height="1.8" fill="black" />
          <rect x="0" y="67.5" width="120" height="1.8" fill="black" />
          <rect x="0" y="71" width="120" height="1.8" fill="black" />
          <rect x="0" y="74.5" width="120" height="1.8" fill="black" />
          <rect x="0" y="96" width="120" height="1.8" fill="black" />
          <rect x="0" y="99.5" width="120" height="1.8" fill="black" />
          <rect x="0" y="103" width="120" height="1.8" fill="black" />
          <rect x="0" y="106.5" width="120" height="1.8" fill="black" />
        </mask>
      </defs>

      <circle cx="60" cy="60" r="56" fill="url(#nebulaGlow)" />

      <line x1="20" y1="36" x2="100" y2="86" stroke="#F8F7FA" strokeWidth="4.2" strokeLinecap="round" />
      <line x1="100" y1="36" x2="20" y2="86" stroke="#F8F7FA" strokeWidth="4.2" strokeLinecap="round" />

      <path
        d="M50 28V16L55 21L60 13L65 21L70 16V28H50Z"
        stroke="#F8F7FA"
        strokeWidth="2.4"
        strokeLinejoin="round"
      />
      <circle cx="60" cy="23.5" r="1.4" fill="#F8F7FA" />
      <line x1="50" y1="33" x2="70" y2="33" stroke="#F8F7FA" strokeWidth="2.3" strokeLinecap="round" />
      <line x1="52" y1="37.5" x2="68" y2="37.5" stroke="#F8F7FA" strokeWidth="2.3" strokeLinecap="round" />
      <line x1="54" y1="42" x2="66" y2="42" stroke="#F8F7FA" strokeWidth="2.3" strokeLinecap="round" />

      <g mask="url(#ansStripesMask)" fill="#F8F7FA">
        <path d="M29 48H35L41 77H36.2L35 70.5H29L27.8 77H23L29 48ZM30 66H34L32 54.5L30 66Z" />
        <path d="M81 53.5C81 49.8 83.8 47.8 88.2 47.8C92.5 47.8 95.2 49.8 95.2 53.5V56H90.5V53.6C90.5 52.3 89.6 51.6 88.2 51.6C86.8 51.6 85.9 52.3 85.9 53.6C85.9 58.2 95.4 59.5 95.4 68.8C95.4 74.2 92.4 77.2 88 77.2C83.5 77.2 80.6 74.2 80.6 68.8V66.5H85.3V68.9C85.3 70.4 86.3 71.2 88 71.2C89.6 71.2 90.6 70.4 90.6 68.9C90.6 63.6 81 62.2 81 53.5Z" />
        <path d="M52.5 80H57.2L63.5 97.5V80H68V109H63.6L57 90.8V109H52.5V80Z" />
      </g>
    </svg>
  );
}

function escapeHtml(text) {
  return text
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;');
}

function highlightLine(lineText) {
  const tokenRegex =
    /(°°[\s\S]*?°°|!![^\n]*)|(\/\/.*?\\\\)|\b(siOque|Entons|LoopBar|queagarroyqueledigo|queagarrayquemedice)\b|\b(BEAT|TONE|TRACK|LYRICS)\b|\b(BLEND|SUBTRACT|STACK|SPLIT|WITH|INTO|ON|OFF)\b|\b(\d+(?:\.\d+)?)\b|(\|-|-\||\[|\]|\$|::|!\/|>:|<:|\+\+|:|>|<)/g;

  let output = '';
  let lastIndex = 0;
  let match;

  while ((match = tokenRegex.exec(lineText)) !== null) {
    if (match.index > lastIndex) {
      output += escapeHtml(lineText.slice(lastIndex, match.index));
    }
    const [full, comment, str, kw, type, op, num, sym] = match;
    const safe = escapeHtml(full);
    if (comment) {
      output += `<span class="tok-comment">${safe}</span>`;
    } else if (str) {
      output += `<span class="tok-string">${safe}</span>`;
    } else if (kw) {
      output += `<span class="tok-keyword">${safe}</span>`;
    } else if (type) {
      output += `<span class="tok-type">${safe}</span>`;
    } else if (op) {
      output += `<span class="tok-operator">${safe}</span>`;
    } else if (num) {
      output += `<span class="tok-number">${safe}</span>`;
    } else if (sym) {
      output += `<span class="tok-symbol">${safe}</span>`;
    } else {
      output += safe;
    }
    lastIndex = match.index + full.length;
  }

  if (lastIndex < lineText.length) {
    output += escapeHtml(lineText.slice(lastIndex));
  }

  return output || ' ';
}

function ParseTreeView({ node, depth = 0, expandSignal, onSelectLine }) {
  const [expanded, setExpanded] = useState(depth < 3);

  React.useEffect(() => {
    if (expandSignal.mode === 'expand') {
      setExpanded(true);
    } else if (expandSignal.mode === 'collapse') {
      setExpanded(depth < 1);
    }
  }, [expandSignal, depth]);

  if (!node) {
    return null;
  }

  const hasChildren = Array.isArray(node.children) && node.children.length > 0;

  const pillClass =
    node.kind === 'error'
      ? 'tree-pill-error'
      : node.kind === 'token'
        ? 'tree-pill-token'
        : 'tree-pill-rule';

  return (
    <div className={depth === 0 ? 'tree-node-root' : 'tree-node-wrapper'}>
      <div
        className="tree-node-row"
        onClick={() => {
          if (hasChildren) {
            setExpanded((prev) => !prev);
          } else if (node.line > 0 && onSelectLine) {
            onSelectLine(node.line);
          }
        }}
      >
        <span className="tree-toggle">{hasChildren ? (expanded ? '▼' : '▶') : '•'}</span>
        <span className={pillClass}>{node.label}</span>
        {node.line > 0 && (
          <span className="tree-line-tag">
            L{node.line}:{node.column}
          </span>
        )}
      </div>

      {hasChildren && expanded && (
        <div>
          {node.children.map((child, index) => (
            <ParseTreeView
              key={`${child.label}-${index}`}
              node={child}
              depth={depth + 1}
              expandSignal={expandSignal}
              onSelectLine={onSelectLine}
            />
          ))}
        </div>
      )}
    </div>
  );
}

export default function App() {
  const [activeTab, setActiveTab] = useState('home');
  const [selectedLessonId, setSelectedLessonId] = useState(TUTORIAL_LESSONS[0].id);
  const [code, setCode] = useState(INITIAL_CODE);
  const [consoleView, setConsoleView] = useState('output');
  const [isRunning, setIsRunning] = useState(false);
  const [expandSignal, setExpandSignal] = useState({ mode: 'default', tick: 0 });
  const [result, setResult] = useState({
    executed: false,
    success: true,
    output: '',
    trace: '',
    errors: [],
    parseTree: null
  });

  const fileInputRef = useRef(null);
  const textareaRef = useRef(null);
  const highlightRef = useRef(null);
  const lineNumbersRef = useRef(null);

  const currentLesson =
    TUTORIAL_LESSONS.find((l) => l.id === selectedLessonId) || TUTORIAL_LESSONS[0];
  const lines = useMemo(() => code.split('\n'), [code]);
  const lineCount = Math.max(lines.length, 18);
  const embedVideoUrl = useMemo(() => getDriveEmbedUrl(PROMO_VIDEO_URL), []);

  const errorLineSet = useMemo(() => {
    const set = new Set();
    result.errors.forEach((err) => {
      if (err && typeof err.line === 'number' && err.line > 0) {
        set.add(err.line);
      }
    });
    return set;
  }, [result.errors]);

  const handleEditorScroll = () => {
    if (!textareaRef.current) return;
    const { scrollTop, scrollLeft } = textareaRef.current;
    if (highlightRef.current) {
      highlightRef.current.scrollTop = scrollTop;
      highlightRef.current.scrollLeft = scrollLeft;
    }
    if (lineNumbersRef.current) {
      lineNumbersRef.current.scrollTop = scrollTop;
    }
  };

  const jumpToLine = (lineNumber) => {
    if (!textareaRef.current || lineNumber < 1) return;
    const targetIndex = Math.min(lineNumber - 1, lines.length - 1);
    let charStart = 0;
    for (let i = 0; i < targetIndex; i++) {
      charStart += lines[i].length + 1;
    }
    const charEnd = charStart + lines[targetIndex].length;
    textareaRef.current.focus();
    textareaRef.current.setSelectionRange(charStart, charEnd);
    const targetScrollTop = Math.max(0, (targetIndex - 3) * 24);
    textareaRef.current.scrollTop = targetScrollTop;
    handleEditorScroll();
  };

  const handleTryCode = (snippet) => {
    setCode(snippet);
    setResult({
      executed: false,
      success: true,
      output: '',
      trace: '',
      errors: [],
      parseTree: null
    });
    setActiveTab('editor');
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  const handleRunCode = async () => {
    setIsRunning(true);
    try {
      const response = await fetch(`${API_URL}/api/execute`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ code })
      });

      if (!response.ok) {
        throw new Error(`Error HTTP ${response.status} al comunicarse con el servidor Java.`);
      }

      const data = await response.json();
      const parsedErrors = Array.isArray(data.errors) ? data.errors : [];
      setResult({
        executed: true,
        success: Boolean(data.success),
        output: data.output || '',
        trace: data.trace || '',
        errors: parsedErrors,
        parseTree: data.parseTree || null
      });
      if (parsedErrors.length > 0 && consoleView !== 'tree') {
        setConsoleView('output');
      }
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
            message: `No se pudo conectar con la API en ${API_URL}. Verifica que el servidor Java esté activo. Detalle: ${err.message}`
          }
        ],
        parseTree: null
      });
    } finally {
      setIsRunning(false);
    }
  };

  const handleImportFile = (event) => {
    const file = event.target.files?.[0];
    if (!file) return;
    const reader = new FileReader();
    reader.onload = (e) => {
      const text = typeof e.target?.result === 'string' ? e.target.result : '';
      setCode(text);
      setResult({
        executed: false,
        success: true,
        output: '',
        trace: '',
        errors: [],
        parseTree: null
      });
    };
    reader.readAsText(file);
    event.target.value = '';
  };

  const handleExportFile = () => {
    const blob = new Blob([code], { type: 'text/plain;charset=utf-8' });
    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = 'programa.ans';
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
  };

  const handleClear = () => {
    setCode('');
    setResult({
      executed: false,
      success: true,
      output: '',
      trace: '',
      errors: [],
      parseTree: null
    });
  };

  const handleKeyDown = (e) => {
    if (e.key === 'Tab') {
      e.preventDefault();
      const start = e.target.selectionStart;
      const end = e.target.selectionEnd;
      const updated = code.substring(0, start) + '    ' + code.substring(end);
      setCode(updated);
      requestAnimationFrame(() => {
        if (textareaRef.current) {
          textareaRef.current.selectionStart = start + 4;
          textareaRef.current.selectionEnd = start + 4;
        }
      });
    }
  };

  return (
    <div className="app-shell">
      <header className="navbar">
        <div className="navbar-inner">
          <button className="brand" onClick={() => setActiveTab('home')}>
            <AnestesiaEmblem size={42} />
            <div className="brand-titles">
              <span className="brand-main">ANESTESIA</span>
              <span className="brand-sub">10 AÑOS DESPUÉS</span>
            </div>
            <span className="brand-badge">.ANS</span>
          </button>

          <nav className="nav-links">
            <button
              className={`nav-btn ${activeTab === 'home' ? 'active' : ''}`}
              onClick={() => setActiveTab('home')}
            >
              Inicio
            </button>
            <button
              className={`nav-btn ${activeTab === 'tutorial' ? 'active' : ''}`}
              onClick={() => setActiveTab('tutorial')}
            >
              Tutorial Interactivo
            </button>
            <button
              className={`nav-btn ${activeTab === 'blocks' ? 'active' : ''}`}
              onClick={() => setActiveTab('blocks')}
            >
              Estudio de Bloques
            </button>
            <button
              className={`nav-btn ${activeTab === 'editor' ? 'active' : ''}`}
              onClick={() => setActiveTab('editor')}
            >
              Playground .ANS
            </button>
          </nav>
        </div>
      </header>

      <main className="main-container">
        {activeTab === 'home' && (
          <section>
            <div className="hero-grid">
              <div>
                <span className="eyebrow">Lenguajes y Autómatas II • Compilador ANTLR4</span>
                <h1 className="hero-title">
                  Escribe barras con flow y compases en <span>Anestesia7</span>
                </h1>
                <p className="hero-desc">
                  Inspirado en la identidad de Anestesia y la lírica de Charles Ans. Modela
                  frecuencias, tiempos y estructuras de control como si mezclaras pistas en el
                  estudio, respaldado por nuestro intérprete real en Java.
                </p>
                <div className="hero-actions">
                  <button className="btn btn-magenta" onClick={() => setActiveTab('editor')}>
                    Abrir Playground .ANS
                  </button>
                  <button className="btn btn-cyan" onClick={() => setActiveTab('blocks')}>
                    Armar con Bloques
                  </button>
                  <button className="btn btn-gold" onClick={() => setActiveTab('tutorial')}>
                    Explorar Tutorial
                  </button>
                </div>
              </div>

              <div className="emblem-showcase">
                <div className="emblem-nebula" />
                <AnestesiaEmblem size={160} />
                <div className="emblem-caption">
                  <div className="emblem-caption-title">ANESTESIA</div>
                  <div className="emblem-caption-sub">10 AÑOS DESPUÉS</div>
                </div>
                <div className="smile-palette-bar">
                  <span
                    className="palette-chip"
                    style={{ background: 'rgba(244,196,48,0.16)', color: '#F4C430' }}
                  >
                    siOque
                  </span>
                  <span
                    className="palette-chip"
                    style={{ background: 'rgba(56,189,248,0.16)', color: '#38BDF8' }}
                  >
                    BEAT / TONE
                  </span>
                  <span
                    className="palette-chip"
                    style={{ background: 'rgba(46,204,113,0.16)', color: '#2ECC71' }}
                  >
                    BLEND
                  </span>
                  <span
                    className="palette-chip"
                    style={{ background: 'rgba(192,132,252,0.16)', color: '#C084FC' }}
                  >
                    //LYRICS\\
                  </span>
                </div>
              </div>
            </div>

            {embedVideoUrl && (
              <div className="video-section">
                <div className="video-card">
                  <div className="video-card-header">
                    <div className="video-card-title">
                      <span className="dot dot-magenta" />
                      <span>Demostración en Video • Anestesia7 (.ANS)</span>
                    </div>
                    <a
                      href={PROMO_VIDEO_URL}
                      target="_blank"
                      rel="noreferrer"
                      className="btn btn-secondary btn-sm"
                    >
                      Ver en Google Drive
                    </a>
                  </div>
                  <div className="video-frame-wrapper">
                    <iframe
                      src={embedVideoUrl}
                      title="Presentación Anestesia7"
                      allow="autoplay; fullscreen"
                      allowFullScreen
                    />
                  </div>
                </div>
              </div>
            )}

            <div className="code-card" style={{ marginBottom: '1.75rem' }}>
              <div className="code-card-header">
                <div className="dots">
                  <span className="dot dot-magenta" />
                  <span className="dot dot-gold" />
                  <span className="dot dot-emerald" />
                </div>
                <span>demo_anestesia7.ans</span>
                <button
                  className="btn btn-secondary btn-sm"
                  onClick={() => handleTryCode(HERO_SNIPPET)}
                >
                  Probar en Playground
                </button>
              </div>
              <pre className="code-pre">
                {HERO_SNIPPET.split('\n').map((ln, idx) => (
                  <span
                    key={idx}
                    className="code-line-span"
                    dangerouslySetInnerHTML={{ __html: highlightLine(ln) }}
                  />
                ))}
              </pre>
            </div>

            <div className="features-grid">
              <div className="feature-card">
                <h3 style={{ color: 'var(--smile-cyan)' }}>Tipos Musicales Nativos</h3>
                <p>
                  Declara enteros como <strong>BEAT</strong>, flotantes como <strong>TONE</strong>,
                  booleanos <strong>TRACK</strong> (ON/OFF) y cadenas <strong>LYRICS</strong>.
                </p>
              </div>
              <div className="feature-card">
                <h3 style={{ color: 'var(--smile-emerald)' }}>Estudio Visual de Bloques</h3>
                <p>
                  Construye programas arrastrando o combinando piezas lógicas sin memorizar
                  delimitadores y compílalos al instante.
                </p>
              </div>
              <div className="feature-card">
                <h3 style={{ color: 'var(--smile-gold)' }}>Detección Exacta de Errores</h3>
                <p>
                  Identifica errores léxicos, sintácticos y semánticos señalando línea, columna y
                  resaltado directo en el código fuente.
                </p>
              </div>
              <div className="feature-card">
                <h3 style={{ color: 'var(--smile-lavender)' }}>Árbol Sintáctico y PDF</h3>
                <p>
                  Inspecciona el AST generado por ANTLR4 y descarga un reporte PDF completo con
                  resultados, errores y jerarquía sintáctica.
                </p>
              </div>
            </div>
          </section>
        )}

        {activeTab === 'tutorial' && (
          <section className="tutorial-layout">
            <aside className="tutorial-sidebar">
              <h3>Temario del Lenguaje</h3>
              {TUTORIAL_LESSONS.map((lesson) => (
                <button
                  key={lesson.id}
                  className={`lesson-nav-item ${lesson.id === selectedLessonId ? 'active' : ''}`}
                  onClick={() => setSelectedLessonId(lesson.id)}
                >
                  {lesson.title}
                </button>
              ))}
            </aside>

            <article className="lesson-content">
              <div className="lesson-header">
                <span className="eyebrow">{currentLesson.badge}</span>
                <h2>{currentLesson.title}</h2>
              </div>

              <p className="hero-desc">{currentLesson.description}</p>

              <div className="lesson-section-label">Estructura Sintáctica</div>
              <div className="code-card">
                <pre className="code-pre">
                  {currentLesson.syntax.split('\n').map((ln, idx) => (
                    <span
                      key={idx}
                      className="code-line-span"
                      dangerouslySetInnerHTML={{ __html: highlightLine(ln) }}
                    />
                  ))}
                </pre>
              </div>

              <div className="lesson-example-header">
                <div className="lesson-section-label" style={{ margin: 0 }}>
                  Ejemplo Ejecutable (.ANS)
                </div>
                <button
                  className="btn btn-magenta btn-sm"
                  onClick={() => handleTryCode(currentLesson.code)}
                >
                  Probar código en Playground
                </button>
              </div>

              <div className="code-card">
                <div className="code-card-header">
                  <span>{currentLesson.id}.ans</span>
                  <span style={{ color: 'var(--smile-emerald)' }}>Validado para ANTLR4</span>
                </div>
                <pre className="code-pre">
                  {currentLesson.code.split('\n').map((ln, idx) => (
                    <span
                      key={idx}
                      className="code-line-span"
                      dangerouslySetInnerHTML={{ __html: highlightLine(ln) }}
                    />
                  ))}
                </pre>
              </div>
            </article>
          </section>
        )}

        {activeTab === 'blocks' && (
          <BlockStudio
            apiUrl={API_URL}
            onOpenInPlayground={handleTryCode}
            highlightLine={highlightLine}
          />
        )}

        {activeTab === 'editor' && (
          <section>
            <div className="editor-toolbar">
              <div className="toolbar-group">
                <button
                  className="btn btn-emerald btn-sm"
                  onClick={handleRunCode}
                  disabled={isRunning}
                >
                  {isRunning ? 'Interpretando...' : '▶ Ejecutar Código'}
                </button>
                <button
                  className="btn btn-gold btn-sm"
                  onClick={() => handleTryCode(INITIAL_CODE)}
                >
                  Ejemplo Inicial
                </button>
                <button
                  className="btn btn-cyan btn-sm"
                  onClick={() =>
                    exportExecutionToPdf({
                      code,
                      result,
                      sourceLabel: 'Playground .ANS'
                    })
                  }
                  disabled={!code.trim()}
                >
                  Descargar PDF
                </button>
              </div>

              <div className="toolbar-group">
                <input
                  ref={fileInputRef}
                  type="file"
                  accept=".ans,.ANS,.txt"
                  style={{ display: 'none' }}
                  onChange={handleImportFile}
                />
                <button
                  className="btn btn-secondary btn-sm"
                  onClick={() => fileInputRef.current?.click()}
                >
                  Importar .ANS
                </button>
                <button className="btn btn-secondary btn-sm" onClick={handleExportFile}>
                  Exportar .ANS
                </button>
                <button className="btn btn-secondary btn-sm" onClick={handleClear}>
                  Limpiar
                </button>
              </div>
            </div>

            <div className="workspace-grid">
              <div className="pane">
                <div className="pane-header">
                  <span>Editor Anestesia7 (main.ans)</span>
                  <span style={{ color: 'var(--smile-cyan)', fontFamily: 'var(--font-mono)' }}>
                    {lines.length} líneas
                  </span>
                </div>
                <div className="editor-body">
                  <div ref={lineNumbersRef} className="line-numbers">
                    {Array.from({ length: lineCount }, (_, idx) => {
                      const num = idx + 1;
                      const isErr = errorLineSet.has(num);
                      return (
                        <div
                          key={num}
                          className={`line-num-row ${isErr ? 'line-error' : ''}`}
                          title={isErr ? `Error detectado en la línea ${num}` : undefined}
                        >
                          {num}
                        </div>
                      );
                    })}
                  </div>

                  <div className="editor-stack">
                    <pre ref={highlightRef} className="editor-highlight-layer" aria-hidden="true">
                      {lines.map((ln, idx) => {
                        const num = idx + 1;
                        const isErr = errorLineSet.has(num);
                        return (
                          <span
                            key={idx}
                            className={`code-line-span ${isErr ? 'code-line-error' : ''}`}
                            dangerouslySetInnerHTML={{ __html: highlightLine(ln) }}
                          />
                        );
                      })}
                    </pre>

                    <textarea
                      ref={textareaRef}
                      className="code-textarea"
                      value={code}
                      onChange={(e) => setCode(e.target.value)}
                      onScroll={handleEditorScroll}
                      onKeyDown={handleKeyDown}
                      spellCheck={false}
                      placeholder="Escribe aquí tu código en Anestesia7 (.ANS)..."
                    />
                  </div>
                </div>
              </div>

              <div className="pane">
                <div className="pane-header">
                  <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem' }}>
                    <span>Consola</span>
                    {result.executed && (
                      <span
                        className={`status-pill ${result.success ? 'status-ok' : 'status-err'}`}
                      >
                        {result.success
                          ? 'Éxito'
                          : `${result.errors.length} ${result.errors.length === 1 ? 'Error' : 'Errores'}`}
                      </span>
                    )}
                  </div>

                  <div className="console-tabs">
                    <button
                      className={`console-tab ${consoleView === 'output' ? 'active' : ''}`}
                      onClick={() => setConsoleView('output')}
                    >
                      Salida
                    </button>
                    <button
                      className={`console-tab ${consoleView === 'tree' ? 'active' : ''}`}
                      onClick={() => setConsoleView('tree')}
                    >
                      Árbol Sintáctico
                    </button>
                    <button
                      className={`console-tab ${consoleView === 'trace' ? 'active' : ''}`}
                      onClick={() => setConsoleView('trace')}
                    >
                      Traza
                    </button>
                  </div>
                </div>

                <div className="console-body">
                  {!result.executed && (
                    <div className="muted-placeholder">
                      Presiona "Ejecutar Código" para analizar, visualizar el árbol sintáctico y
                      ejecutar tu programa en Java ANTLR4.
                    </div>
                  )}

                  {result.executed && result.errors.length > 0 && (
                    <div className="error-list">
                      {result.errors.map((err, i) => (
                        <div key={i} className="error-card">
                          <div className="error-card-top">
                            <span className="error-badge">
                              {err.type} • Línea {err.line}, Columna {err.column}
                            </span>
                            {err.line > 0 && (
                              <button
                                className="error-loc-btn"
                                onClick={() => jumpToLine(err.line)}
                              >
                                Ir a línea {err.line}
                              </button>
                            )}
                          </div>
                          <div className="error-msg">{err.message}</div>
                        </div>
                      ))}
                    </div>
                  )}

                  {result.executed && consoleView === 'output' && (
                    <div className="output-text">
                      {result.output
                        ? result.output
                        : result.success
                          ? 'Programa ejecutado correctamente sin instrucciones de impresión.'
                          : ''}
                    </div>
                  )}

                  {result.executed && consoleView === 'tree' && (
                    <div>
                      {result.parseTree ? (
                        <>
                          <div className="tree-toolbar">
                            <button
                              className="btn btn-secondary btn-sm"
                              onClick={() =>
                                setExpandSignal((s) => ({ mode: 'expand', tick: s.tick + 1 }))
                              }
                            >
                              Expandir Todo
                            </button>
                            <button
                              className="btn btn-secondary btn-sm"
                              onClick={() =>
                                setExpandSignal((s) => ({ mode: 'collapse', tick: s.tick + 1 }))
                              }
                            >
                              Colapsar
                            </button>
                            <button
                              className="btn btn-gold btn-sm"
                              onClick={() =>
                                exportExecutionToPdf({
                                  code,
                                  result,
                                  sourceLabel: 'Árbol Sintáctico .ANS'
                                })
                              }
                            >
                              Exportar Árbol en PDF
                            </button>
                          </div>
                          <ParseTreeView
                            node={result.parseTree}
                            expandSignal={expandSignal}
                            onSelectLine={jumpToLine}
                          />
                        </>
                      ) : (
                        <div className="muted-placeholder">No se generó árbol sintáctico.</div>
                      )}
                    </div>
                  )}

                  {result.executed && consoleView === 'trace' && (
                    <div className="output-text">
                      {result.trace || 'Sin traza de ejecución disponible.'}
                    </div>
                  )}
                </div>
              </div>
            </div>
          </section>
        )}
      </main>

      <footer className="footer">
        Anestesia7 (.ANS) • 10 Años Después • Lenguajes y Autómatas II • Instituto Tecnológico de
        Morelia
      </footer>
    </div>
  );
}