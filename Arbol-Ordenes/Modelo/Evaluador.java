import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Evaluador {

    public static String[] evaluaExpresion(List<NodoExpresion> posOrden) {
        Stack<String> pila = new Stack<>();
        List<String> instrucciones = new ArrayList<>();
        int contadorTemp = 1;

        for (NodoExpresion nodo : posOrden) {
            Token token = nodo.token;

            switch (token.type) {
                case NUMERIC:
                case VARIABLE:
                    pila.push(token.value);
                    break;

                case OPERAND:
                    String derecha = pila.pop();
                    String izquierda = pila.pop();
                    String temp = "temp" + contadorTemp++;

                    instrucciones.add(temp + " = " + izquierda + " " + token.value + " " + derecha);
                    pila.push(temp);
                    break;

                default:
                    throw new RuntimeException("Token de tipo desconocido: " + token.value);
            }
        }

        return instrucciones.toArray(new String[0]);
    }

    public static String[] calculaPlanEvaluacion(ArbolExpresion arbol) {
        String[] instrucciones = evaluaExpresion(arbol.posOrdenNodos());

        StringBuilder expresionOriginal = new StringBuilder();
        for (Token token : arbol.tokens) {
            expresionOriginal.append(token.value);
        }

        List<String> plan = new ArrayList<>();
        plan.add("Resultado = " + expresionOriginal);
        plan.addAll(List.of(instrucciones));

        if (instrucciones.length > 0) {
            plan.add("Resultado = temp" + instrucciones.length);
        }

        return plan.toArray(new String[0]);
    }
}