package generics.TALLER;

import java.util.Iterator;
import java.util.List;

public class Ej4_IteradorInverso<T> implements Iterator<T> {

    private List<T> lista;
    private int indice;

    public Ej4_IteradorInverso(List<T> lista) {
        this.lista = lista;
        this.indice = lista.size() - 1;
    }

    @Override
    public boolean hasNext() {
        return indice >= 0;
    }

    @Override
    public T next() {
        T elemento = lista.get(indice);
        indice--;
        return elemento;
    }
}
