package generics.TALLER;

import java.util.*;

public class Ej4_Repositorio<T> implements Iterable<T> {

    private List<T> lista = new ArrayList<>();

    public void agregar(T elemento) {
        lista.add(elemento);
    }

    public T obtener(int indice) {
        return lista.get(indice);
    }

    @Override
    public Iterator<T> iterator() {
        return lista.iterator();
    }

    public Iterator<T> iteratorInverso() {
        return new Ej4_IteradorInverso<>(lista);
    }
}
