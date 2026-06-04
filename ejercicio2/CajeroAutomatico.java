package ejercicio2;

public class CajeroAutomatico implements Retiro {

    @Override
    public void retirar(double monto) {
        System.out.println("💵 Retirando $" + monto + " desde el Cajero Automático.");
    }
}