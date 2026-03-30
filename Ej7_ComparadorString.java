package generics.TALLER;

public class Ej7_ComparadorString implements Ej7_Comparador<String> {

    @Override
    public int comparar(String a, String b) {
        return a.compareTo(b);
    }
}
