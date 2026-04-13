package ficheros0.nio;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class E7 {
    public static void main(String[] args) {
        Path ruta = Path.of("archivos", "nio0", "saludo.txt");

        try {
            // Leemos todo el contenido de una vez
            String contenido = Files.readString(ruta);
            System.out.println("Contenido del archivo: " + contenido);
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}