public class Transferencia implements Pagable {

    private final double COMISION = 0.02; // 2%

    @Override
    public void procesarPago(double monto) {

        if (monto <= 0) {
            System.out.println("Error: el monto debe ser mayor a cero");
            return;
        }

        double total = monto + (monto * COMISION);

        System.out.println("Transferencia bancaria realizada.");
        System.out.println("Monto original: $" + monto);
        System.out.println("Comisión: $" + (monto * COMISION));
        System.out.println("Total transferido: $" + total);
    }
}