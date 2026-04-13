package ficheros0.io;

import java.nio.file.*;
import java.util.stream.Stream;

public class BuscadorRecursivo {
    public static void main(String[] args) {
        Path raiz = Path.of("C:", "Windows");

        // Try-with-resources es OBLIGATORIO para evitar pérdidas de memoria (memory leaks)
        // al mantener manejadores de directorios abiertos en el sistema operativo.
        try (Stream<Path> arbol = Files.walk(raiz)) {

            arbol.filter(Files::isRegularFile) // Filtramos para no procesar carpetas, solo archivos
                    .filter(ruta -> ruta.toString().endsWith(".java")) // Solo código fuente Java
                    .forEach(ruta -> System.out.println("Encontrado: " + ruta.toAbsolutePath()));

        } catch (Exception e) {
            System.err.println("Error de lectura: " + e.getMessage());
        }
    }
}