lexer grammar Analex;
// Lexer Rules
FUN: 'fun';
ENDFUN: 'endfun';
INPUT: 'input';
OUTPUT: 'output';
RETURN: 'return';
IF: 'if';
ELSE: 'else';
ENDIF: 'endif';
WHILE: 'while';
ENDWHILE: 'endwhile';
ELEMENT: 'element';
SIZE: 'size';
REST: 'rest';
APPEND: 'append';

// Operators and Delimiters
PLUS: '+';
MINUS: '-';
TIMES: '*';
ASSIG: '=';
EQUAL: '==';
GREATER: '>';
LESS: '<';
NOT: 'not';
AND: 'and';
OR: 'or';
OPENP: '(';
CLOSEDP: ')';
OPENB: '[';
CLOSEDB: ']';
OPENBRACE: '{';
CLOSEDBRACE: '}';
COLON: ':';
SEMI: ';';
COMMA: ',';

// Literals and Identifiers
IDENT: [a-zA-Z_] [a-zA-Z_0-9]*;
NUMBER: [0-9]+;

// Text
TEXTPRE: 'pre:' (.)*? '}';
TEXTPOST: 'post: ' (.)*? '}';
TEXTINV: 'inv: ' (.)*? '}';
TEXTASS: 'ass: ' (.)*? '}';

// Whitespace
WS: [ \t\r\n]+ -> skip;
