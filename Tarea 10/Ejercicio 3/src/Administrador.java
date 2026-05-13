public class Administrador implements Autenticable, Reportable, Gestionable {

    @Override
    public boolean iniciarSesion(String usuario, String clave) {

        if (usuario == "admin" && clave == "admin123") {
            System.out.println("Inicio de sesión correcto para Administrador");
            return true;
        }

        System.out.println("Usuario o clave incorrectos");
        return false;
    }

    @Override
    public void generarReporte() {
        System.out.println("El administrador generó un reporte");
    }

    @Override
    public void gestionarDatos() {
        System.out.println("El administrador está gestionando datos");
    }
}