package Tokens;

public class Identifier extends Token {
    String value;

    public Identifier(String value) {
        this.value = value;
    }

    public String value() {
        return this.value;
    }
}
