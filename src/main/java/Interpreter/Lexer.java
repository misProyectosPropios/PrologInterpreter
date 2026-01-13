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

    List<Token> scanTokens() {
    while (!isAtEnd()) {
        // We are at the beginning of the next lexeme.
        start = current;
        scanToken();
    }
    //tokens.add(new Token(EOF, "", null, line));
    return tokens;
    }

    private boolean isAtEnd() {
        return current >= source.length();
    }

    private void scanToken() {
        char c = advance();
        //switch (c) {
        //case '(': addToken(LEFT_PAREN); break;
        //case ')': addToken(RIGHT_PAREN); break;
        //case '{': addToken(LEFT_BRACE); break;
        //case '}': addToken(RIGHT_BRACE); break;
        //case ',': addToken(COMMA); break;
        //case '.': addToken(DOT); break;
        //case '-': addToken(MINUS); break;
        //case '+': addToken(PLUS); break;
        //case ';': addToken(SEMICOLON); break;
        //case '*': addToken(STAR); break;
        //}
    }

    private char advance() {
        current++;
        return source.charAt(current - 1);
    }
    
    /*
    private void addToken(TokenType type) {
        addToken(type, null);
    }
    
    private void addToken(TokenType type, Object literal) {
        String text = source.substring(start, current);
        tokens.add(new Token(type, text, literal, line));
    }*/

    /*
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
        */
}
