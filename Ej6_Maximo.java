package generics.TALLER;

import java.util.Arrays;
import java.util.List;

public class Ej6_Maximo {

    public static <T extends Comparable<T>> T maximo(List<T> lista) {
        T max = lista.get(0);
        for (T elemento : lista) {
            if (elemento.compareTo(max) > 0) {
                max = elemento;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(3, 7, 2, 9, 4);
        System.out.println("Maximo enteros: " + maximo(numeros));

        List<String> palabras = Arrays.asList("banana", "manzana", "cereza");
        System.out.println("Maximo strings: " + maximo(palabras));

        List<Double> decimales = Arrays.asList(1.5, 3.7, 2.1);
        System.out.println("Maximo doubles: " + maximo(decimales));
    }
}
