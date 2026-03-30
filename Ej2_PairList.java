package generics.TALLER;

import java.util.ArrayList;
import java.util.Iterator;

public class Ej2_PairList<K, V> {

    private ArrayList<Ej2_Pair<K, V>> pares = new ArrayList<>();

    public void agregar(K clave, V valor) {
        pares.add(new Ej2_Pair<>(clave, valor));
    }

    public void eliminar(K clave) {
        Iterator<Ej2_Pair<K, V>> it = pares.iterator();
        while (it.hasNext()) {
            Ej2_Pair<K, V> par = it.next();
            if (par.getClave().equals(clave)) {
                it.remove();
            }
        }
    }

    public V obtener(K clave) {
        for (Ej2_Pair<K, V> par : pares) {
            if (par.getClave().equals(clave)) {
                return par.getValor();
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return pares.toString();
    }
}
