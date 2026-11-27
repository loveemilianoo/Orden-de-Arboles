import java.util.ArrayList;
import java.util.List;

public class Tokenizer {

    public static Token[] tokenize(String expresion) {
        List<Token> tokens = new ArrayList<>();

        StringBuilder tokenActual = new StringBuilder();

        for (int i = 0; i < expresion.length(); i++) {
            char a = expresion.charAt(i);

            if (Character.isWhitespace(a)) {
                if (tokenActual.length() > 0) {
                    tokens.add(new Token(tokenActual.toString(), classify(tokenActual.toString())));
                    tokenActual.setLength(0);
                }
                continue;
            }
            if ("()+-*/^".indexOf(a) >= 0) {
                if (tokenActual.length() > 0) {
                    tokens.add(new Token(tokenActual.toString(), classify(tokenActual.toString())));
                    tokenActual.setLength(0);
                }
                tokens.add(new Token(String.valueOf(a), (a == '(' || a == ')') ? TokenType.PAREN : TokenType.OPERAND));
            } else {
                tokenActual.append(a);
            }
        }
        if (tokenActual.length() > 0) {
            tokens.add(new Token(tokenActual.toString(), classify(tokenActual.toString())));
        }
        return tokens.toArray(new Token[0]);
    }

    private static TokenType classify(String text) {
        if (text.equalsIgnoreCase("div") || text.equalsIgnoreCase("mod")) {
            return TokenType.OPERAND;
        }
        if (text.matches("\\d+(\\.\\d+)?")) {
            return TokenType.NUMERIC;
        }
        if (text.matches("[A-Za-z_][A-Za-z0-9_]*")) {
            return TokenType.VARIABLE;
        }
        return TokenType.UNKNOWN;
    }
}