package loggingsystem;

/**
 *
 * @author sanchezyander
 */
public class Main {

    public static void main(String[] args) {
        Logger<Usuario> loggerUsuarios = new Logger<>("logs_usuarios.txt");
        Usuario u1 = new Usuario("Ana Pérez", "ana@example.com");
        Usuario u2 = new Usuario("Carlos López", "carlos@example.com");
        
//        creacion
        loggerUsuarios.logEvent("CREACIÓN", u1);
        loggerUsuarios.logEvent("CREACIÓN", u2);

//        actualizacion
        u1.setEmail("ana.perez@example.com");
        loggerUsuarios.logEvent("ACTUALIZACIÓN", u1);

//        eliminacion
        loggerUsuarios.logEvent("ELIMINACIÓN", u2);

//        guardado
        loggerUsuarios.saveLogs();

        System.out.println("Operaciones registradas y guardadas en logs_usuarios.txt");

    }

}
