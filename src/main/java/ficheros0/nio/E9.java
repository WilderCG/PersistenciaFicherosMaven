package ficheros0.nio;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class E9 {
    public static void main(String[] args) {

        String homeUsuario = System.getProperty("user.home");
        Path origen = Path.of(homeUsuario, "Downloads", "informe.pdf");
        Path destino = Path.of(homeUsuario, "Documents", "informe.pdf");

        try {
            // Movemos con la opción de reemplazar (sobrescribir)
            Files.move(origen, destino, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Archivo movido con éxito.");

        } catch (IOException e) {
            System.err.println("Error al mover el archivo: " + e.getMessage());
        }
    }
}