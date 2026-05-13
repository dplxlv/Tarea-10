public class Main {

    public static void main(String[] args) {

        PagoEfectivo efectivo = new PagoEfectivo();
        PagoTarjeta tarjeta = new PagoTarjeta();
        Transferencia transferencia = new Transferencia();

        efectivo.procesarPago(100);
        System.out.println();

        tarjeta.procesarPago(200);
        System.out.println();

        transferencia.procesarPago(300);
        System.out.println();

        // Prueba de validación
        efectivo.procesarPago(-50);
    }
}