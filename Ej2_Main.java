package generics.TALLER;

public class Ej2_Main {

    public static void main(String[] args) {
        Ej2_PairList<String, Integer> lista = new Ej2_PairList<>();

        lista.agregar("uno", 1);
        lista.agregar("dos", 2);
        lista.agregar("tres", 3);

        System.out.println(lista);
        System.out.println("Valor de 'dos': " + lista.obtener("dos"));

        lista.eliminar("dos");
        System.out.println(lista);
    }
}
