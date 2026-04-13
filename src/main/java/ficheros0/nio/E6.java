package ficheros0.nio;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class E6 {
    public static void main(String[] args) {
        // Esta es la manera antigua... que me hago mayor... es lo que hay...
        // Path ruta = Paths.get("archivos", "nio0").resolve("saludo.txt");
        // Ahora se utiliza:
        Path ruta = Path.of("archivos", "nio0", "saludo.txt");
        String contenido = "¡Hola NIO.2!";

        try {
            // Comprobamos previamente si la ruta del archivo existe:
            Path carpeta = ruta.getParent();
            if (Files.notExists(carpeta))
                Files.createDirectories(carpeta); // Creamos la carpeta si no existe...
                // Fíjate que está en plural, eso hace que cree la ruta entera, carpetas y subcarpetas...

            Files.writeString(ruta, contenido);
            System.out.println("Archivo creado con éxito.");
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo: " + e.getMessage());
            // Recuerda que deberías gestionar el resto de excepciones, pero ya tendremos tiempo...
        }
    }
}