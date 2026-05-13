public class Supervisor implements Autenticable, Reportable {

    @Override
    public boolean iniciarSesion(String usuario, String clave) {

        if (usuario == "supervisor" && clave == "super123") {
            System.out.println("Inicio de sesión correcto para Supervisor.");
            return true;
        }

        System.out.println("Usuario o clave incorrectos.");
        return false;
    }

    @Override
    public void generarReporte() {
        System.out.println("El supervisor generó un reporte.");
    }
}