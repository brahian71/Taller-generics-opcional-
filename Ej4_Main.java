package generics.TALLER;

import java.util.Iterator;

public class Ej4_Main {

    public static void main(String[] args) {
        Ej4_Repositorio<String> repo = new Ej4_Repositorio<>();

        repo.agregar("hooolaaa");
        repo.agregar("chaaaooo");
        repo.agregar("luuegooo");

        System.out.println("Recorrido normal (for-each):");
        for (String s : repo) {
            System.out.println(s);
        }

        System.out.println("\nRecorrido inverso:");
        Iterator<String> it = repo.iteratorInverso();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
