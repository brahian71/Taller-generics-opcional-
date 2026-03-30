package generics.TALLER;

import java.time.LocalDate;

public class Ej1_Tarea<T> {

    private String descripcion;
    private int prioridad;
    private LocalDate fechaVencimiento;
    private T dato;

    public Ej1_Tarea(String descripcion, int prioridad, LocalDate fechaVencimiento, T dato) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fechaVencimiento = fechaVencimiento;
        this.dato = dato;
    }

    public String getDescripcion() { return descripcion; }
    public int getPrioridad() { return prioridad; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public T getDato() { return dato; }

    @Override
    public String toString() {
        return descripcion + " | prioridad: " + prioridad + " | fecha: " + fechaVencimiento;
    }
}
