package ficheros0.io;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class PersistenciaBasica {
    public static void main(String[] args) {
        Path rutaArchivo = Path.of("datos.txt");

        try {
            // 1. ESCRITURA BÁSICA (Sobrescribe el archivo si existe, lo crea si no)
            Files.writeString(rutaArchivo, "Primera línea de log.\n");

            // 2. ESCRITURA EN MODO 'APPEND' (Añadir al final sin borrar lo anterior)
            Files.writeString(
                    rutaArchivo,
                    "Segunda línea de log.\n",
                    StandardOpenOption.APPEND
            );

            // 3. LECTURA COMPLETA
            // Carga todo el texto en la memoria RAM en un solo String
            String contenido = Files.readString(rutaArchivo);
            System.out.println(contenido);

        } catch (Exception e) {
            System.err.println("Error de I/O: " + e.getMessage());
        }
    }
}