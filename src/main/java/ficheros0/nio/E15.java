package ficheros0.nio;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.*;
import java.io.IOException;
import java.util.List;

public class E15 {
    public static void main(String[] args) {
        // 1. Lista de vehículos
        List<VehiculoDTO> lista = List.of(
                new VehiculoDTO("1111-AAA", "Toyota", 2020),
                new VehiculoDTO("2222-BBB", "Honda", 2021),
                new VehiculoDTO("3333-CCC", "Ford", 2022)
        );

        ObjectMapper mapper = new ObjectMapper();
        Path carpeta = Path.of("archivos", "nio0", "exportacion_vehiculos");

        try {
            // 2. Crear carpeta si no existe
            // Fíjate que en este caso ya ni miramos si existe... la función createDirectories lo hace sola
            // En el otro ejercicio lo he dejado, por qué si... no sé...
            Files.createDirectories(carpeta);

            // 3. Recorrer y guardar cada uno
            for (int i = 0; i < lista.size(); i++) {
                String nombreArchivo = "vehiculo_" + (i + 1) + ".json";
                Path rutaArchivo = carpeta.resolve(nombreArchivo);

                // Convertimos a JSON y escribimos directamente al archivo
                mapper.writeValue(rutaArchivo.toFile(), lista.get(i));
                //**** Reflexiona por qué aquí usamos un for normal...
            }

            // 4. Guardarlos todos en el mismo archivo.
            Path rutaTodos = carpeta.resolve("vehiculos.json");

            // Le pasas la lista completa en lugar de un solo vehículo
            mapper.writerWithDefaultPrettyPrinter().writeValue(rutaTodos.toFile(), lista);

            System.out.println("Exportación completada con éxito.");

        } catch (IOException e) {
            System.err.println("Error en la exportación: " + e.getMessage());
        }
    }
}