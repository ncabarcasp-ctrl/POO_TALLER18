package ejercicio2;

public class PruebaBanco {

    public static void main(String[] args) {

        Retiro cajero = new CajeroAutomatico();

        AppMovil app = new AppMovil();

        System.out.println("--- Cajero Automático ---");
        cajero.retirar(200000);

        System.out.println();

        System.out.println("--- Aplicación Móvil ---");
        app.transferir(500000);
        app.retirar(100000);
        app.pagarFactura(85000);
    }
}