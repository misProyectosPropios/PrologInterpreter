package Interpreter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Tokens.Token;

public class Lexer {
    
    private int start = 0;
    private int current = 0;
    private int line = 1;
    String source;

    ArrayList<Token> tokens = new ArrayList<>();

    public Lexer(String source) {
        this.source = source;
    }

    public void scanningText() {
        /* Gramática de prolog

            Comentarios: %
            Hechos: nombre(arg1, arg2, ..., argn).
            ReglasDeInferencia: nombre(arg1, arg2, ... , argn).
            ReglasDeInferencia: nombre(arg1, arg2, ... , argn) :- Pred1() , Pred2() ... PredN().
            ReglasDeInferencia: nombre(arg1, arg2, ... , argn) :- Pred1() ; Pred2() ... PredN().
        */

        for(int i = 0; i < this.source.length(); i++) {

        }
    }

    Optional<List<Token>> scanTokens() {
        String[] clauses = source.split("(?<=\\.)");

        for (String clause : clauses) {
            if(!endsWithColon(clause)) {
                return Optional.empty();
            }
            Optional<String> name = functorName(clause);
            if (!name.isPresent()) {
                return Optional.empty();
            }
        

            
        }
        //tokens.add(new Token(EOF, "", null, line)); 
        return Optional.of(tokens);
    }

    private Optional<String> functorName(String s) {
    int i = s.indexOf('(');
    if (i == -1) {
        return Optional.empty();
    }
    return Optional.of(s.substring(0, i));
    }

    private boolean endsWithColon(String str) {
        return str.length() > 0 && str.charAt(str.length() - 1) == '.';
    }
}
