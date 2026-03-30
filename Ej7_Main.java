package generics.TALLER;

public class Ej7_Main {

    public static void main(String[] args) {
        Ej7_ComparadorNumero compNum = new Ej7_ComparadorNumero();
        System.out.println("Comparar 5 y 10: " + compNum.comparar(5, 10));
        System.out.println("Comparar 10 y 5: " + compNum.comparar(10, 5));
        System.out.println("Comparar 5 y 5: " + compNum.comparar(5, 5));

        System.out.println();

        Ej7_ComparadorString compStr = new Ej7_ComparadorString();
        System.out.println("Comparar 'ana' y 'carlos': " + compStr.comparar("ana", "carlos"));
        System.out.println("Comparar 'carlos' y 'ana': " + compStr.comparar("carlos", "ana"));
        System.out.println("Comparar 'ana' y 'ana': " + compStr.comparar("ana", "ana"));
    }
}
