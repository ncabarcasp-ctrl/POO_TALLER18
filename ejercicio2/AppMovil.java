package ejercicio2;

public class AppMovil implements Transferencia, Retiro, PagoFactura {

    @Override
    public void transferir(double monto) {
        System.out.println("📲 Transfiriendo $" + monto + " a través de la App.");
    }

    @Override
    public void retirar(double monto) {
        System.out.println("📲 Generando código para retiro sin tarjeta por $" + monto);
    }

    @Override
    public void pagarFactura(double monto) {
        System.out.println("📲 Pagando factura de servicios por $" + monto);
    }
}