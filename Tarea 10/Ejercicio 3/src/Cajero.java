public class Cajero implements Autenticable, Gestionable {

    @Override
    public boolean iniciarSesion(String usuario, String clave) {

        if (usuario == "cajero" && clave == "123") {
            System.out.println("Inicio correcto");
            return true;
        }

        System.out.println("Datos incorrectos");
        return false;
    }

    @Override
    public void gestionarDatos() {
        System.out.println("Gestionando pagos");
    }
}