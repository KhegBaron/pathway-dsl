grammar Pathway;

program: statement+ EOF;

statement
    : loadStatement
    | defineStatement
    | applyStatement
    | auditStatement
    | ruleStatement
    ;

loadStatement
    : 'load' ('procedures' | 'patients') 'from' STRING ';'
    ;

defineStatement
    : 'define' 'pathway' IDENTIFIER '{'
        'from' 'procedures' 'where' IDENTIFIER '==' STRING ';'
      '}'
    ;

applyStatement
    : 'apply' 'pathway' IDENTIFIER 'to' 'patients' ';'
    ;

auditStatement
    : 'audit' 'pathway' IDENTIFIER '{'
        auditBody+
      '}'
    ;

ruleStatement
    : 'rule' IDENTIFIER '{'
        auditBody+
      '}'
    ;

auditBody
    : checkStatement
    | useRuleStatement
    | conditionalWarn
    ;

checkStatement
    : 'check' 'required_stages' ':' 'all' ';'
    | 'check' IDENTIFIER ':' BOOL ';'
    | 'check' ('max_gap_days' | 'min_gap_days') 'between' IDENTIFIER 'and' IDENTIFIER ':' NUMBER ';'
    ;

useRuleStatement
    : 'use' 'rule' IDENTIFIER ';'
    ;

conditionalWarn
    : 'if' IDENTIFIER '==' BOOL 'then' 'warn' STRING ';'
    ;

// Lexer Rules
BOOL        : 'true' | 'false' ;
IDENTIFIER  : [a-zA-Z_][a-zA-Z_0-9]* ;
STRING      : '"' (~["\r\n])* '"' ;
NUMBER      : [0-9]+ ;
WS          : [ \t\r\n]+ -> skip ;
