package generics.TALLER;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Ej5_SpliceStack {

    public static Stack<Integer> spliceStack(Stack<Integer> s, int i, int j) {
        List<Integer> lista = new ArrayList<>(s);

        Stack<Integer> nuevaPila = new Stack<>();
        for (int k = i; k < j; k++) {
            nuevaPila.push(lista.get(k));
        }

        s.clear();
        for (int k = 0; k < lista.size(); k++) {
            if (k < i || k >= j) {
                s.push(lista.get(k));
            }
        }

        return nuevaPila;
    }

    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);
        pila.push(50);

        System.out.println("Pila antes: " + pila);

        Stack<Integer> extraidos = spliceStack(pila, 1, 3);

        System.out.println("Pila original: " + pila);
        System.out.println("Pila extraida: " + extraidos);
    }
}
