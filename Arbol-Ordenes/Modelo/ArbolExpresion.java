import java.util.List;
import java.util.ArrayList;

public class ArbolExpresion {
    public NodoExpresion raiz;
    public int posicion;
    public Token[] tokens;

    public ArbolExpresion(String expresionFija) {
        this.tokens = Tokenizer.tokenize(expresionFija);
        this.posicion = 0;
        this.raiz = expresion();

        if (posicion < tokens.length) {
            throw new RuntimeException("Tokens sobrando " + tokens[posicion]);
        }
    }

    private boolean esOperador(String... validos) {
        if (posicion >= tokens.length || tokens[posicion].type != TokenType.OPERAND) {
            return false;
        }
        for (String v : validos) {
            if (tokens[posicion].value.equals(v)) {
                return true;
            }
        }
        return false;
    }

    public NodoExpresion expresion() {
        NodoExpresion nodo = termino();
        while (esOperador("+", "-")) {
            Token operador = tokens[posicion++];
            NodoExpresion der = termino();
            nodo = new NodoExpresion(operador, nodo, der);
        }
        return nodo;
    }

    public NodoExpresion termino() {
        NodoExpresion nodo = exponente();
        while (esOperador("*", "/", "div", "mod")) {
            Token operador = tokens[posicion++];
            NodoExpresion der = exponente();
            nodo = new NodoExpresion(operador, nodo, der);
        }
        return nodo;
    }

    public NodoExpresion exponente() {
        NodoExpresion nodo = factor();
        while (esOperador("^")) {
            Token operador = tokens[posicion++];
            NodoExpresion der = factor();
            nodo = new NodoExpresion(operador, nodo, der);
        }
        return nodo;
    }

    public NodoExpresion factor() {
        if (posicion >= tokens.length) {
            throw new RuntimeException("Expresion incompleta");
        }

        Token token = tokens[posicion];

        if (token.value.equals("(")) {
            posicion++;
            NodoExpresion nodo = expresion();
            if (posicion >= tokens.length || !tokens[posicion].value.equals(")")) {
                throw new RuntimeException("Parentesis no balanceado");
            }
            posicion++;
            return nodo;
        }

        if (token.type != TokenType.NUMERIC && token.type != TokenType.VARIABLE) {
            throw new RuntimeException("Se esperaba un operando y se encontró: " + token);
        }

        posicion++;
        return new NodoExpresion(token, null, null);
    }

    // ORDENES
    // PREORDEN
    public String preOrden() {
        return preOrden(raiz);
    }

    public static String preOrden(NodoExpresion actual) {
        if (actual == null) {
            return "";
        }
        String preOrden = "";
        preOrden += actual.token + " ";
        preOrden += preOrden(actual.izq) + " ";
        preOrden += preOrden(actual.der) + " ";
        return preOrden;
    }

    // ORDEN
    public String orden() {
        return orden(raiz);
    }

    public static String orden(NodoExpresion actual) {
        if (actual == null) {
            return "";
        }
        String orden = "";
        orden += orden(actual.izq) + " ";
        orden += actual.token + " ";
        orden += orden(actual.der) + " ";
        return orden;
    }

    // POSORDEN
    public String posOrden() {
        return posOrden(raiz);
    }

    public static String posOrden(NodoExpresion actual) {
        if (actual == null) {
            return "";
        }
        String posOrden = "";
        posOrden += posOrden(actual.izq) + " ";
        posOrden += posOrden(actual.der) + " ";
        posOrden += actual.token + " ";
        return posOrden;
    }

    public List<NodoExpresion> posOrdenNodos() {
        List<NodoExpresion> lista = new ArrayList<>();
        posOrdenNodos(raiz, lista);
        return lista;
    }

    private static void posOrdenNodos(NodoExpresion actual, List<NodoExpresion> lista) {
        if (actual == null) {
            return;
        }
        posOrdenNodos(actual.izq, lista);
        posOrdenNodos(actual.der, lista);
        lista.add(actual);
    }
}