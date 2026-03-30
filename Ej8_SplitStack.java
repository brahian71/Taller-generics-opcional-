package generics.TALLER;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Ej8_SplitStack {

    public static Ej2_Pair<Stack<Integer>, Stack<Integer>> splitStack(Stack<Integer> s, int i) {
        List<Integer> lista = new ArrayList<>(s);

        Stack<Integer> primera = new Stack<>();
        for (int k = 0; k < i; k++) {
            primera.push(lista.get(k));
        }

        Stack<Integer> segunda = new Stack<>();
        for (int k = i; k < lista.size(); k++) {
            segunda.push(lista.get(k));
        }

        return new Ej2_Pair<>(primera, segunda);
    }

    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);
        pila.push(50);

        System.out.println("Pila original: " + pila);

        Ej2_Pair<Stack<Integer>, Stack<Integer>> resultado = splitStack(pila, 2);

        System.out.println("Primera subpila (0 a i): " + resultado.getClave());
        System.out.println("Segunda subpila (i al tope): " + resultado.getValor());
    }
}
