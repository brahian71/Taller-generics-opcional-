package generics.TALLER;

import java.util.*;

public class Ej1_ListaDeTareas<T> {

    private ArrayList<Ej1_Tarea<T>> tareas = new ArrayList<>();

    public void agregar(Ej1_Tarea<T> tarea) {
        tareas.add(tarea);
    }

    public ArrayList<Ej1_Tarea<T>> obtenerPorPrioridad(int prioridad) {
        ArrayList<Ej1_Tarea<T>> resultado = new ArrayList<>();
        for (Ej1_Tarea<T> t : tareas) {
            if (t.getPrioridad() == prioridad) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    public void mostrarOrdenadoPorFecha() {
        ArrayList<Ej1_Tarea<T>> copia = new ArrayList<>(tareas);
        Collections.sort(copia, (a, b) ->
            a.getFechaVencimiento().compareTo(b.getFechaVencimiento())
        );
        for (Ej1_Tarea<T> t : copia) {
            System.out.println(t);
        }
    }
}
