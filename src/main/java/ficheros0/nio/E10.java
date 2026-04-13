package ficheros0.nio;

import java.nio.file.*;
import java.io.IOException;
import java.util.stream.Stream;

public class E10 {
    public static void main(String[] args) {
        Path ruta = Paths.get("archivos", "nio0", "servidor.log");

        // El bloque try-with-resources cierra el Stream automáticamente
        // Files.lines no lee el archivo, solo abre un apuntador al principio del archivo.
        try (Stream<String> lineas = Files.lines(ruta)) {

            // Usamos el Stream para tomar solo las 5 primeras
            // después, cierra el grifo
            lineas.limit(5).forEach(System.out::println);

        } catch (IOException e) {
            System.err.println("Error al leer el log: " + e.getMessage());
        }
    }
}