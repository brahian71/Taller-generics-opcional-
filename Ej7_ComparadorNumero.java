package generics.TALLER;

public class Ej7_ComparadorNumero implements Ej7_Comparador<Number> {

    @Override
    public int comparar(Number a, Number b) {
        return Double.compare(a.doubleValue(), b.doubleValue());
    }
}
