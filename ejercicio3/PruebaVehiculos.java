package ejercicio3;

public class PruebaVehiculos {

    public static void main(String[] args) {

        Conducible miCoche = new Coche();
        Camion miCamion = new Camion();

        System.out.println("--- Operaciones del Coche ---");
        miCoche.conducir();

        System.out.println();

        System.out.println("--- Operaciones del Camión ---");
        miCamion.conducir();
        miCamion.cargarMercancia();
    }
}