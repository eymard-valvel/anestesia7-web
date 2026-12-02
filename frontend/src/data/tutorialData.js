export const PROMO_VIDEO_URL =
  'https://drive.google.com/file/d/1A2hF-qR754QqygRbY-MnNw6WroXXn0ph/view?usp=sharing';

export const INITIAL_CODE = `BEAT tempo : 120 $
TONE volumen : 0.85 $
TRACK pistaActiva : ON $
LYRICS titulo : //Anestesia - 10 Años Después\\\\ $

queagarroyqueledigo |- //Iniciando pista:\\\\ -| $
queagarroyqueledigo |- titulo -| $

LoopBar |- BEAT compas : 1 $ compas <: 4 $ compas++ -| [
    tempo : tempo BLEND 5 $
    siOque |- tempo > 130 -| [
        queagarroyqueledigo |- //Tempo elevado, ajustando mezcla\\\\ -| $
    ] Entons siOque |- tempo > 125 -| [
        queagarroyqueledigo |- //Tempo moderado\\\\ -| $
    ] Entons [
        queagarroyqueledigo |- //Tempo estable\\\\ -| $
    ]
]

queagarroyqueledigo |- //Tempo final en BPM:\\\\ -| $
queagarroyqueledigo |- tempo -| $`;

export const HERO_SNIPPET = `BEAT bpm : 92 $
LYRICS disco : //Anestesia - 10 Años Después\\\\ $
queagarroyqueledigo |- disco -| $
LoopBar |- BEAT barra : 1 $ barra <: 3 $ barra++ -| [
    queagarroyqueledigo |- barra -| $
]`;

export const INITIAL_BLOCKS = [
  {
    id: 'blk-1',
    type: 'declaracion',
    dataType: 'BEAT',
    name: 'bpm',
    value: '95'
  },
  {
    id: 'blk-2',
    type: 'declaracion',
    dataType: 'LYRICS',
    name: 'pista',
    value: 'Anestesia 7 - Studio Session'
  },
  {
    id: 'blk-3',
    type: 'impresion',
    mode: 'expr',
    value: 'pista'
  },
  {
    id: 'blk-4',
    type: 'ciclo_for',
    iterator: 'compas',
    start: '1',
    op: '<:',
    limit: '3',
    children: [
      {
        id: 'blk-4-1',
        type: 'asignacion',
        target: 'bpm',
        left: 'bpm',
        op: 'BLEND',
        right: '10'
      },
      {
        id: 'blk-4-2',
        type: 'condicional',
        left: 'bpm',
        op: '>',
        right: '110',
        hasElse: true,
        children: [
          {
            id: 'blk-4-2-1',
            type: 'impresion',
            mode: 'text',
            value: 'Drop encendido en el beat'
          }
        ],
        elseChildren: [
          {
            id: 'blk-4-2-2',
            type: 'impresion',
            mode: 'text',
            value: 'Calentando motores'
          }
        ]
      }
    ]
  },
  {
    id: 'blk-5',
    type: 'impresion',
    mode: 'expr',
    value: 'bpm'
  }
];

export const TUTORIAL_LESSONS = [
  {
    id: 'intro',
    title: '1. Introducción y Sintaxis Básica',
    badge: 'Fundamentos',
    description:
      'Anestesia7 (.ANS) traduce la estructura de una producción musical a código. Toda instrucción finaliza con el delimitador de corte de flow ($), los bloques o compases se encierran entre corchetes [ ] y los argumentos se agrupan con |- y -|.',
    syntax: `BEAT tempo : 90 $\nqueagarroyqueledigo |- //Flow activado\\\\ -| $`,
    code: `BEAT tempo : 90 $
queagarroyqueledigo |- //Bienvenido a Anestesia 7 (.ANS)\\\\ -| $
queagarroyqueledigo |- tempo -| $`
  },
  {
    id: 'tipos',
    title: '2. Tipos de Datos y Variables',
    badge: 'Variables',
    description:
      'El lenguaje dispone de 4 tipos de datos nativos inspirados en una consola de audio: BEAT (enteros), TONE (decimales), TRACK (booleanos ON/OFF) y LYRICS (cadenas encerradas entre // y \\\\).',
    syntax: `BEAT entero : 120 $\nTONE flotante : 440.5 $\nTRACK booleano : ON $\nLYRICS texto : //Verso uno\\\\ $`,
    code: `BEAT bpm : 110 $
TONE ganancia : 0.75 $
TRACK grabando : ON $
LYRICS pista : //Beat Melancólico\\\\ $

queagarroyqueledigo |- pista -| $
queagarroyqueledigo |- bpm -| $
queagarroyqueledigo |- ganancia -| $
queagarroyqueledigo |- grabando -| $`
  },
  {
    id: 'aritmetica',
    title: '3. Asignaciones y Operadores Aritméticos',
    badge: 'Operadores',
    description:
      'La asignación utiliza dos puntos (:). Las operaciones matemáticas se expresan con palabras clave de mezcla: BLEND (+), SUBTRACT (-), STACK (*) y SPLIT (/), además de incremento unitario (++).',
    syntax: `resultado : |- a BLEND b -| STACK 2 $\ncontador++ $`,
    code: `BEAT base : 80 $
BEAT extra : 20 $
BEAT mezcla : |- base BLEND extra -| STACK 2 $
TONE mitad : mezcla SPLIT 4.0 $
mezcla++ $

queagarroyqueledigo |- mezcla -| $
queagarroyqueledigo |- mitad -| $`
  },
  {
    id: 'relacionales',
    title: '4. Expresiones Lógicas y Relacionales',
    badge: 'Comparación',
    description:
      'Para comparar frecuencias, tiempos o valores se emplean los operadores mayor (>), menor (<), mayor o igual (>:), menor o igual (<:), igualdad exacta (::) y diferencia (!/).',
    syntax: `TRACK esIgual : a :: b $\nTRACK esDistinto : a !/ b $`,
    code: `BEAT frecuenciaA : 440 $
BEAT frecuenciaB : 440 $
TRACK afinado : frecuenciaA :: frecuenciaB $
TRACK distinta : frecuenciaA !/ 220 $
TRACK grave : frecuenciaA < 200 $

queagarroyqueledigo |- afinado -| $
queagarroyqueledigo |- distinta -| $
queagarroyqueledigo |- grave -| $`
  },
  {
    id: 'decision',
    title: '5. Estructuras de Decisión',
    badge: 'Condicionales',
    description:
      'El flujo condicional se controla mediante siOque (if), Entons siOque (else if) y Entons (else). La condición se evalúa dentro de |- ... -| y el cuerpo se delimita con [ ... ].',
    syntax: `siOque |- condicion -| [\n    ...\n] Entons siOque |- otra -| [\n    ...\n] Entons [\n    ...\n]`,
    code: `BEAT decibeles : 88 $

siOque |- decibeles >: 95 -| [
    queagarroyqueledigo |- //Saturación en el master\\\\ -| $
] Entons siOque |- decibeles >: 80 -| [
    queagarroyqueledigo |- //Nivel óptimo de mezcla\\\\ -| $
] Entons [
    queagarroyqueledigo |- //Señal demasiado baja\\\\ -| $
]`
  },
  {
    id: 'repeticion',
    title: '6. Estructuras de Repetición (LoopBar)',
    badge: 'Ciclos',
    description:
      'LoopBar permite repetir compases de forma controlada. Recibe inicialización, condición e incremento separados por $ dentro de |- ... -|.',
    syntax: `LoopBar |- BEAT i : 1 $ i <: 4 $ i++ -| [\n    ...\n]`,
    code: `BEAT acumulador : 0 $

LoopBar |- BEAT compas : 1 $ compas <: 5 $ compas++ -| [
    acumulador : acumulador BLEND compas $
    queagarroyqueledigo |- compas -| $
]

queagarroyqueledigo |- //Suma total de compases:\\\\ -| $
queagarroyqueledigo |- acumulador -| $`
  },
  {
    id: 'salida',
    title: '7. Instrucciones de Salida Estándar',
    badge: 'Salida',
    description:
      'La instrucción queagarroyqueledigo |- expresion -| $ evalúa cualquier literal, variable o expresión aritmética y envía el resultado a la consola del intérprete. También admite concatenación de texto con BLEND.',
    syntax: `queagarroyqueledigo |- //Pista: \\\\ BLEND nombre -| $`,
    code: `LYRICS sello : //Anestesia 7 Studio\\\\ $
BEAT version : 7 $
queagarroyqueledigo |- //Producción: \\\\ BLEND sello -| $
queagarroyqueledigo |- //Edición número: \\\\ BLEND version -| $`
  }
];