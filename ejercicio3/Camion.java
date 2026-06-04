package ejercicio3;

public class Camion implements Conducible, Cargable {

    @Override
    public void conducir() {
        System.out.println("Conduciendo el camión de carga.");
    }

    @Override
    public void cargarMercancia() {
        System.out.println("Cargando 5 toneladas de mercancía en el camión.");
    }
}