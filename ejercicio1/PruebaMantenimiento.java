package ejercicio1;

public class PruebaMantenimiento {

    public static void main(String[] args) {

        Reparacion tecnico = new Tecnico();
        Limpieza conserje = new PersonalLimpieza();

        System.out.println("--- Sistema de Mantenimiento ---");

        tecnico.reparar();
        conserje.limpiar();
    }
}