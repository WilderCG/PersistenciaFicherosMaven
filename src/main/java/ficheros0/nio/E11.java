package ficheros0.nio;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

public class E11 {

    public static void main(String[] args) {
        // 1. Instanciar el record con los datos solicitados
        VehiculoDTO miCoche = new VehiculoDTO("1234-ABC", "Toyota", 2022);

        // 2. Crear el objeto principal de Jackson
        ObjectMapper mapper = new ObjectMapper();

        try {
            // 3. Convertir el objeto a una cadena JSON (Serialización)
            String jsonResultado = mapper.writeValueAsString(miCoche);

            // 4. Mostrarlo por consola
            System.out.println("Objeto Java convertido a JSON:");
            System.out.println(jsonResultado);

            // Si lo quieres ver con formato indentado (más bonito)
            String jsonBonito = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(miCoche);
            System.out.println(jsonBonito);

        } catch (IOException e) {
            System.err.println("Error al convertir a JSON: " + e.getMessage());
        }
    }
}