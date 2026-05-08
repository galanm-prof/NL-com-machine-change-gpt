
// Grammar for the NL Programming Language

parser grammar Anasint;
options{
	tokenVocab=Analex;
}


// Parser Rules
program: functions instructions EOF;
functions: function (functions)? ;
function: FUN IDENT OPENP (parameters)? CLOSEDP COLON
             precondition
             instructions
             postcondition
          ENDFUN;
precondition: OPENBRACE TEXTPRE ;
postcondition: OPENBRACE TEXTPOST ;
parameters: input_parameters output_parameters ;
input_parameters: INPUT COLON (params)? ;
output_parameters: OUTPUT COLON (params)? ;
params: parameter (COMMA params)? ;
parameter: IDENT ;
instructions: instruction (assertion)? (instructions)? ;
assertion: OPENBRACE TEXTASS ;
instruction: assignment | selection | iteration | ret ;
assignment: IDENT ASSIG expr SEMI ;
selection: IF OPENP condition CLOSEDP COLON instructions
           (ELSE COLON instructions)?
           ENDIF ;
invariant: OPENBRACE TEXTINV ;
iteration: WHILE OPENP condition CLOSEDP COLON
              invariant
              instructions
           ENDWHILE ;
ret: RETURN IDENT SEMI;
condition: NOT condition                  # notCond
         | condition (AND|OR) condition   # logicalCond
         | OPENP condition CLOSEDP        # parenCond
         | predicate                      # predCond
         ;
predicate: expr (GREATER|LESS|EQUAL) expr ;
exprs : expr (COMMA exprs)? ;
expr: NUMBER                                     # numberExpr
    | IDENT OPENP exprs CLOSEDP                  # funcCallExpr
    | IDENT OPENB expr CLOSEDB                   # elementExpr
    | SIZE OPENP expr CLOSEDP                    # sizeExpr
    | expr (PLUS|MINUS|TIMES) expr               # infixExpr
    | REST OPENP expr CLOSEDP                    # restExpr
    | APPEND OPENP expr COMMA expr CLOSEDP       # appendExpr
    | OPENB (exprs)? CLOSEDB                     # listExpr
    | OPENP expr CLOSEDP                         # parenExpr
    | IDENT                                      # idExpr
    ;