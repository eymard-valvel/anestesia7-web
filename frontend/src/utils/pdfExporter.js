function encodeWinAnsi(text) {
  const bytes = [];
  for (let i = 0; i < text.length; i++) {
    const code = text.charCodeAt(i);
    if (code >= 32 && code <= 126) {
      bytes.push(code);
    } else if (code >= 160 && code <= 255) {
      bytes.push(code);
    } else if (code === 10 || code === 13) {
      bytes.push(32);
    } else {
      bytes.push(63);
    }
  }
  return new Uint8Array(bytes);
}

function escapePdfString(text) {
  return text
    .replace(/\\/g, '\\\\')
    .replace(/\(/g, '\\(')
    .replace(/\)/g, '\\)');
}

function wrapText(text, maxChars) {
  const rawLines = String(text || '').split(/\r?\n/);
  const result = [];
  for (const raw of rawLines) {
    if (raw.length <= maxChars) {
      result.push(raw);
      continue;
    }
    let remaining = raw;
    while (remaining.length > maxChars) {
      let splitIdx = remaining.lastIndexOf(' ', maxChars);
      if (splitIdx <= 0) {
        splitIdx = maxChars;
      }
      result.push(remaining.slice(0, splitIdx));
      remaining = remaining.slice(splitIdx).trimStart();
    }
    if (remaining.length > 0) {
      result.push(remaining);
    }
  }
  return result;
}

function flattenParseTree(node, depth = 0, lines = []) {
  if (!node) return lines;
  const indent = '  '.repeat(depth);
  const loc = node.line > 0 ? ` [L${node.line}:${node.column}]` : '';
  lines.push(`${indent}|-- ${node.label}${loc}`);
  if (Array.isArray(node.children)) {
    for (const child of node.children) {
      flattenParseTree(child, depth + 1, lines);
    }
  }
  return lines;
}

export function exportExecutionToPdf({ code, result, sourceLabel = 'Playground .ANS' }) {
  const now = new Date().toLocaleString('es-MX');
  const statusText = !result?.executed
    ? 'PENDIENTE DE EJECUCION'
    : result.success
      ? 'EJECUCION EXITOSA'
      : `CON ERRORES (${result.errors?.length || 0})`;

  const reportEntries = [];

  const pushHeader = (title) => {
    reportEntries.push({ text: '', font: 'F1', size: 10 });
    reportEntries.push({ text: `=== ${title} ===`, font: 'F2', size: 11 });
  };

  reportEntries.push({ text: 'ANESTESIA 7 (.ANS) - REPORTE DE INTERPRETACION', font: 'F2', size: 14 });
  reportEntries.push({ text: 'Lenguajes y Automatas II | Instituto Tecnologico de Morelia', font: 'F1', size: 9 });
  reportEntries.push({ text: `Origen: ${sourceLabel} | Fecha: ${now}`, font: 'F1', size: 9 });
  reportEntries.push({ text: `Estado: ${statusText}`, font: 'F2', size: 10 });

  pushHeader('1. CODIGO FUENTE (.ANS)');
  const codeLines = String(code || '').split(/\r?\n/);
  codeLines.forEach((ln, idx) => {
    const numbered = `${String(idx + 1).padStart(2, '0')} | ${ln}`;
    wrapText(numbered, 84).forEach((wrapped) => {
      reportEntries.push({ text: wrapped, font: 'F3', size: 9 });
    });
  });

  if (result?.errors && result.errors.length > 0) {
    pushHeader('2. ERRORES DETECTADOS');
    result.errors.forEach((err) => {
      const errHeader = `[${err.type}] Linea ${err.line}, Columna ${err.column}:`;
      wrapText(errHeader, 84).forEach((w) => reportEntries.push({ text: w, font: 'F2', size: 9 }));
      wrapText(err.message, 84).forEach((w) => reportEntries.push({ text: `   ${w}`, font: 'F3', size: 9 }));
    });
  }

  pushHeader('3. SALIDA DE CONSOLA');
  const outputText = result?.output
    ? result.output
    : result?.executed
      ? 'Sin instrucciones de salida impresa.'
      : 'El programa aun no ha sido ejecutado.';
  wrapText(outputText, 84).forEach((w) => {
    reportEntries.push({ text: w, font: 'F3', size: 9 });
  });

  if (result?.parseTree) {
    pushHeader('4. ARBOL SINTACTICO (AST - ANTLR4)');
    const treeLines = flattenParseTree(result.parseTree);
    treeLines.forEach((tl) => {
      wrapText(tl, 84).forEach((w) => {
        reportEntries.push({ text: w, font: 'F3', size: 8.5 });
      });
    });
  }

  if (result?.trace) {
    pushHeader('5. TRAZA DEL VISITOR');
    wrapText(result.trace, 84).forEach((w) => {
      reportEntries.push({ text: w, font: 'F3', size: 8.5 });
    });
  }

  const linesPerPage = 48;
  const pages = [];
  for (let i = 0; i < reportEntries.length; i += linesPerPage) {
    pages.push(reportEntries.slice(i, i + linesPerPage));
  }
  if (pages.length === 0) {
    pages.push([{ text: 'Reporte vacio', font: 'F1', size: 10 }]);
  }

  const objects = [];
  const pageCount = pages.length;
  const fontF1Id = 3 + pageCount * 2;
  const fontF2Id = fontF1Id + 1;
  const fontF3Id = fontF1Id + 2;

  objects[1] = '<< /Type /Catalog /Pages 2 0 R >>';

  const kidsRefs = [];
  for (let p = 0; p < pageCount; p++) {
    const pageObjId = 3 + p * 2;
    const contentObjId = pageObjId + 1;
    kidsRefs.push(`${pageObjId} 0 R`);

    objects[pageObjId] =
      `<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] ` +
      `/Resources << /Font << /F1 ${fontF1Id} 0 R /F2 ${fontF2Id} 0 R /F3 ${fontF3Id} 0 R >> >> ` +
      `/Contents ${contentObjId} 0 R >>`;

    const streamOps = ['BT'];
    let y = 748;
    for (const entry of pages[p]) {
      const safe = escapePdfString(entry.text);
      streamOps.push(`/${entry.font} ${entry.size} Tf`);
      streamOps.push(`1 0 0 1 44 ${y} Tm`);
      streamOps.push(`(${safe}) Tj`);
      y -= 14;
    }
    streamOps.push('/F1 8 Tf');
    streamOps.push('1 0 0 1 44 28 Tm');
    streamOps.push(`(Anestesia7 .ANS - Pagina ${p + 1} de ${pageCount}) Tj`);
    streamOps.push('ET');

    const streamBody = streamOps.join('\n');
    const streamBytes = encodeWinAnsi(streamBody);
    objects[contentObjId] = { streamBytes };
  }

  objects[2] = `<< /Type /Pages /Kids [ ${kidsRefs.join(' ')} ] /Count ${pageCount} >>`;
  objects[fontF1Id] = '<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>';
  objects[fontF2Id] = '<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica-Bold /Encoding /WinAnsiEncoding >>';
  objects[fontF3Id] = '<< /Type /Font /Subtype /Type1 /BaseFont /Courier /Encoding /WinAnsiEncoding >>';

  const chunks = [];
  const offsets = [0];
  let currentOffset = 0;

  const pushAscii = (str) => {
    const arr = encodeWinAnsi(str);
    chunks.push(arr);
    currentOffset += arr.length;
  };

  const pushRaw = (arr) => {
    chunks.push(arr);
    currentOffset += arr.length;
  };

  pushAscii('%PDF-1.4\n');

  for (let id = 1; id <= fontF3Id; id++) {
    offsets[id] = currentOffset;
    const obj = objects[id];
    if (typeof obj === 'string') {
      pushAscii(`${id} 0 obj\n${obj}\nendobj\n`);
    } else {
      pushAscii(`${id} 0 obj\n<< /Length ${obj.streamBytes.length} >>\nstream\n`);
      pushRaw(obj.streamBytes);
      pushAscii('\nendstream\nendobj\n');
    }
  }

  const xrefOffset = currentOffset;
  pushAscii(`xref\n0 ${fontF3Id + 1}\n`);
  pushAscii('0000000000 65535 f \n');
  for (let id = 1; id <= fontF3Id; id++) {
    pushAscii(`${String(offsets[id]).padStart(10, '0')} 00000 n \n`);
  }

  pushAscii(
    `trailer\n<< /Size ${fontF3Id + 1} /Root 1 0 R >>\nstartxref\n${xrefOffset}\n%%EOF`
  );

  const totalLength = chunks.reduce((acc, c) => acc + c.length, 0);
  const pdfBuffer = new Uint8Array(totalLength);
  let pos = 0;
  for (const c of chunks) {
    pdfBuffer.set(c, pos);
    pos += c.length;
  }

  const blob = new Blob([pdfBuffer], { type: 'application/pdf' });
  const url = URL.createObjectURL(blob);
  const link = document.createElement('a');
  link.href = url;
  link.download = 'Anestesia7_Reporte.pdf';
  document.body.appendChild(link);
  link.click();
  document.body.removeChild(link);
  URL.revokeObjectURL(url);
}