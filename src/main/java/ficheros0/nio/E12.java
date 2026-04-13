package ficheros0.nio;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.List;

public class E12 {
    public static void main(String[] args) {
        Path ruta = Path.of("archivos", "nio0", "coche.json");

        // 2. Instanciamos el ObjectMapper de Jackson
        ObjectMapper mapper = new ObjectMapper();

        try {
            if (Files.exists(ruta)) {
                // 3. Leemos todo el contenido del archivo a un String
                String contenido = Files.readString(ruta);

                // 4. Convertimos el String JSON a una Lista de objetos VehiculoDTO
                // Usamos TypeReference porque es una lista genérica
                List<VehiculoDTO> listaCoches = mapper.readValue(
                        contenido,
                        new TypeReference<List<VehiculoDTO>>() {}
                );

                // 5. Mostramos los resultados (los 17 coches)
                System.out.println("--- Lista de Vehículos recuperada ---");
                listaCoches.forEach(coche ->
                        System.out.println("Coche: " + coche.marca() + " | Matrícula: " + coche.matricula())
                );
            } else {
                System.err.println("El archivo coche.json no existe en la raíz del proyecto.");
            }
        } catch (IOException e) {
            System.err.println("Error al procesar el JSON con NIO.2: " + e.getMessage());
        }
    }
}
