package ficheros0.io;

import java.nio.file.*;

public class OperacionesFisicas {
    public static void main(String[] args) throws Exception {
        Path logFile = Path.of("auditoria.log");

        // Escribe añadiendo al final, o lo crea si no existe.
        // ¡Garantiza que no borramos el historial anterior!
        Files.writeString(
                logFile,
                "[INFO] Nuevo inicio de sesión.\n",
                StandardOpenOption.CREATE, StandardOpenOption.APPEND
        );
    }
}