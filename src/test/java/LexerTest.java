import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import Interpreter.Lexer;
import Tokens.Colon;
import Tokens.ColonDash;
import Tokens.Comma;
import Tokens.Dot;
import Tokens.EOF;
import Tokens.Identifier;
import Tokens.LBrace;
import Tokens.LParen;
import Tokens.Minus;
import Tokens.Plus;
import Tokens.RBrace;
import Tokens.RParen;
import Tokens.Semicolon;
import Tokens.Star;
import Tokens.Token;

public class LexerTest {
    
    @Test
    void addition() {
        assertEquals(2, 1 + 1);
    }


    @Test
    void lexerAddAtLeastOneElement() {
        Lexer scanner = new Lexer("");
        
        List<Token> scan = scanner.scanTokens();
        assertFalse(scan.isEmpty(), "Scanner doesnt add at least one TOKEN (EOF)"); 
        assertTrue(scan.get(scan.size() - 1) instanceof EOF);
    }

    @Test
    void lexerColonDash() {
        Lexer scanner = new Lexer(":-");
        List<Token> scan = scanner.scanTokens();
        assertTrue(scan.get(0) instanceof ColonDash);
        assertTrue(scan.get(scan.size() - 1) instanceof EOF);
    }

    @Test
    void singleCharacterTokens() {
        Lexer scanner = new Lexer("(),{}.+-*;:");
        List<Token> tokens = scanner.scanTokens();

        assertEquals(12, tokens.size()); // 8 tokens + EOF
        assertTrue(tokens.get(0) instanceof LParen);
        assertTrue(tokens.get(1) instanceof RParen);
        assertTrue(tokens.get(2) instanceof Comma);
        assertTrue(tokens.get(3) instanceof LBrace);
        assertTrue(tokens.get(4) instanceof RBrace);
        assertTrue(tokens.get(5) instanceof Dot);
        assertTrue(tokens.get(6) instanceof Plus);
        assertTrue(tokens.get(7) instanceof Minus);
        assertTrue(tokens.get(8) instanceof Star);
        assertTrue(tokens.get(9) instanceof Semicolon);
        assertTrue(tokens.get(10) instanceof Colon);
        assertTrue(tokens.get(11) instanceof EOF);
        
        
    }

    @Test
    void lexerCommentIgnored() {
        Lexer scanner = new Lexer("% comment\n:-");
        List<Token> tokens = scanner.scanTokens();

        assertTrue(tokens.get(0) instanceof ColonDash);
        assertTrue(tokens.get(1) instanceof EOF);
    }

    @Test
    void lexerIdentifier() {
        Lexer scanner = new Lexer("parent.");
        List<Token> tokens = scanner.scanTokens();
        assertTrue(tokens.get(0) instanceof Identifier);
        Identifier idToken = (Identifier) tokens.get(0);
        assertTrue(idToken.value().equals("parent"));
        assertTrue(tokens.get(1) instanceof Dot);
        assertEquals(3, tokens.size()); // IDENTIFIER, Dot, EOF
    }

    
    @Test
    void lexerSimpleFact() {
        Lexer scanner = new Lexer("parent(john, mary).");
        List<Token> tokens = scanner.scanTokens();

        assertTrue(tokens.get(0) instanceof Identifier); // parent
        assertTrue(tokens.get(1) instanceof LParen);
        assertTrue(tokens.get(2) instanceof Identifier); // john
        Identifier idToken = (Identifier) tokens.get(2);
        assertTrue(idToken.value().equals("john"));

        assertTrue(tokens.get(3) instanceof Comma);
        assertTrue(tokens.get(4) instanceof Identifier); // mary
        idToken = (Identifier) tokens.get(4);
        assertTrue(idToken.value().equals("mary"));
        
        assertTrue(tokens.get(5) instanceof RParen);
        assertTrue(tokens.get(6) instanceof Dot);
        assertTrue(tokens.get(7) instanceof EOF);
    }

    @Test
    void lexerNumberFollowedByDot() {
        Lexer scanner = new Lexer("42.");
        List<Token> tokens = scanner.scanTokens();

        assertEquals(3, tokens.size());
        assertTrue(tokens.get(0) instanceof Tokens.IntegerToken);
        assertTrue(tokens.get(1) instanceof Dot);
    }

    @Test
    void lexerFloatLiteral() {
        Lexer scanner = new Lexer("3.14.");
        List<Token> tokens = scanner.scanTokens();

        assertTrue(tokens.get(0) instanceof Tokens.IntegerToken); // rename later
    }
}
