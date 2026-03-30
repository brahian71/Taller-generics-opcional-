package generics.TALLER;

import java.util.ArrayList;
import java.util.List;

public class Ej10_Main {

    public static void alquilarVehiculos(List<? extends Ej10_Vehiculo> vehiculos) {
        for (Ej10_Vehiculo v : vehiculos) {
            v.alquilar();
        }
    }

    public static void main(String[] args) {
        List<Ej10_Auto> autos = new ArrayList<>();
        autos.add(new Ej10_Auto());
        autos.add(new Ej10_Auto());

        List<Ej10_Moto> motos = new ArrayList<>();
        motos.add(new Ej10_Moto());

        List<Ej10_Camion> camiones = new ArrayList<>();
        camiones.add(new Ej10_Camion());
        camiones.add(new Ej10_Camion());

        System.out.println("--- Alquilando autos ---");
        alquilarVehiculos(autos);

        System.out.println("--- Alquilando motos ---");
        alquilarVehiculos(motos);

        System.out.println("--- Alquilando camiones ---");
        alquilarVehiculos(camiones);
    }
}
