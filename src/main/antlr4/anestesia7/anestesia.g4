grammar anestesia;

programa : instruccion* EOF ;

instruccion : expresion FIN_INSTRUCCION?
            | asignacion FIN_INSTRUCCION?
            | condicional
            | declaracion
            | incremento
            | impresion
            | ciclo_for ;

expresion : aritmetica | comparacion ;

aritmetica : termino ((OP_SUMA | OP_RESTA) termino)* ;

comparacion : aritmetica (OP_MAY | OP_MEN | OP_MAY_IG | OP_MEN_IG | OP_COMPA) aritmetica ;

asignacion : ID OP_ASIG expresion ;

declaracion : tipo_dato ID (OP_ASIG expresion)? FIN_INSTRUCCION ;

tipo_dato : T_ENT | T_FLOT | T_BOOL | T_STR ;

incremento : ID OP_INCREMENT FIN_INSTRUCCION ;

impresion : PRINT PAR_IZ expresion PAR_DE FIN_INSTRUCCION ;

condicional : IF PAR_IZ comparacion PAR_DE bloque
              (ELSE_IF PAR_IZ comparacion PAR_DE bloque)*
              (ELSE bloque)? ;

ciclo_for : FOR PAR_IZ inicializacion_for FIN_INSTRUCCION
            condicion_for FIN_INSTRUCCION
            incremento_for PAR_DE bloque ;

inicializacion_for : declaracion_for | asignacion | ;

condicion_for : comparacion | ;

incremento_for : ID OP_INCREMENT | asignacion | ;

declaracion_for : tipo_dato ID (OP_ASIG expresion)? ;

bloque : LLAVE_IZ instruccion* LLAVE_DE ;

termino : factor ((OP_MULT | OP_DIV) factor)* ;

factor : ENT | FLOT | BOOL | STR | ID | PAR_IZ expresion PAR_DE ;

// Palabras reservadas
IF : 'siOque' ;
ELSE_IF : 'Entons siOque' ;
ELSE : 'Entons' ;
FOR : 'LoopBar' ;
PRINT : 'queagarroyqueledigo' ;
SCANNER : 'queagarrayquemedice' ;
T_ENT : 'BEAT' ;
T_FLOT : 'TONE' ;
T_BOOL : 'TRACK' ;
T_STR : 'LYRICS' ;

BOOL : 'ON' | 'OFF' ;
OP_SUMA : 'BLEND' ;
OP_RESTA : 'SUBTRACT' ;
OP_MULT : 'STACK' ;
OP_DIV : 'SPLIT' ;

WITH : 'WITH' ;
INTO : 'INTO' ;
OP_ASIG : ':' ;
OP_MAY : '>' ;
OP_MEN : '<' ;
OP_MAY_IG : '>:' ;
OP_MEN_IG : '<:' ;
OP_COMPA : '::' ;
OP_INCREMENT : '++' ;
OP_DIFERENTE : '!/' ;
PAR_IZ : '|-' ;
PAR_DE : '-|' ;
LLAVE_IZ : '[' ;
LLAVE_DE : ']' ;
FIN_INSTRUCCION : '$' ;
RANGO : '..' ;
MICROFONO : '!' ;
COMENTARIO_LINEA : '!!' ~[\r\n]* -> skip ;
COMENTARIO_BLOQUE : '°°' .*? '°°' -> skip ;
ENT : [0-9]+ ;
FLOT : [0-9]+ '.' [0-9]+ ;
STR : '//' .*? '\\\\' ;

ID : [a-zA-Z_] [a-zA-Z_0-9]* ;
WS : [ \t\r\n]+ -> skip ;