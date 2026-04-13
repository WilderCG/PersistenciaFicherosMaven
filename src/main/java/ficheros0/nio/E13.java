package ficheros0.nio;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

record EmpleadoDTO(
        @JsonProperty("identificador_empleado")
        String id,

        @JsonIgnore
        double sueldo,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
        LocalDate fechaContratacion
) {}

// Ten cuidado con los records, fíjate que las propiedades van separadas por comas, a palo seco... pim pam...

public class E13 {
    public static void main(String[] args) {
        EmpleadoDTO empleado = new EmpleadoDTO("EMP-001", 2500.50, LocalDate.of(2023, 5, 15));
        ObjectMapper mapper = new ObjectMapper();

        // ¡IMPORTANTE! Registrar el módulo para que entienda LocalDate
        mapper.registerModule(new JavaTimeModule());

        // para que el JSON se vea ordenado en la consola
        // mapper.enable(SerializationFeature.INDENT_OUTPUT);

        try {
            // 3. Convertimos a String JSON
            String json = mapper.writeValueAsString(empleado);

            // 4. Imprimimos el resultado
            System.out.println("JSON GENERADO:");
            System.out.println(json);

            // Ara lo guardamos en un fichero:
            Path rutaFichero = Path.of("archivos", "nio0", "datos_empleado.json");
            Files.writeString(rutaFichero, json);

        } catch (Exception e) {
            System.err.println("Error al serializar: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
