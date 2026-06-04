package ejercicio1;

public class Tecnico implements Reparacion {

    @Override
    public void reparar() {
        System.out.println("El técnico está reparando el equipo defectuoso.");
    }
}