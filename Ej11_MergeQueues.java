package generics.TALLER;

import java.util.LinkedList;
import java.util.Queue;

public class Ej11_MergeQueues {

    public static <T> Queue<T> mergeQueues(Queue<T> cola1, Queue<T> cola2) {
        Queue<T> resultado = new LinkedList<>();

        while (!cola1.isEmpty() && !cola2.isEmpty()) {
            resultado.add(cola1.poll());
            resultado.add(cola2.poll());
        }

        while (!cola1.isEmpty()) {
            resultado.add(cola1.poll());
        }

        while (!cola2.isEmpty()) {
            resultado.add(cola2.poll());
        }

        return resultado;
    }

    public static void main(String[] args) {
        Queue<Integer> cola1 = new LinkedList<>();
        cola1.add(1);
        cola1.add(3);
        cola1.add(5);

        Queue<Integer> cola2 = new LinkedList<>();
        cola2.add(2);
        cola2.add(4);
        cola2.add(6);

        System.out.println("Cola 1: " + cola1);
        System.out.println("Cola 2: " + cola2);

        Queue<Integer> resultado = mergeQueues(cola1, cola2);
        System.out.println("Resultado: " + resultado);
    }
}
