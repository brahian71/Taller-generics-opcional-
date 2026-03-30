package generics.TALLER;

import java.time.LocalDate;

public class Ej1_Main {

    public static void main(String[] args) {
        Ej1_ListaDeTareas<String> lista = new Ej1_ListaDeTareas<>();

        lista.agregar(new Ej1_Tarea<>("Comprar leche", 2, LocalDate.of(2024, 6, 30), "Lunes"));
        lista.agregar(new Ej1_Tarea<>("Pagar luz", 1, LocalDate.of(2024, 6, 25), "Martes"));
        lista.agregar(new Ej1_Tarea<>("Llamar al doctor", 3, LocalDate.of(2024, 7, 5), "Miercoles"));

        System.out.println("Tareas de prioridad 2:");
        for (Ej1_Tarea<String> t : lista.obtenerPorPrioridad(2)) {
            System.out.println(t);
        }

        System.out.println("\nTareas ordenadas por fecha:");
        lista.mostrarOrdenadoPorFecha();
    }
}
