public class NodoExpresion {
    public Token token;
    public NodoExpresion izq, der;

    public NodoExpresion(Token token, NodoExpresion izq, NodoExpresion der) {
        this.token = token;
        this.der = der;
        this.izq = izq;
    }

}