package ficheros0.io;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

// 1. DEFINIMOS NUESTRO DTO (Record inmutable)
record FacturaDTO(
        @JsonProperty("id_factura") String idFactura,
        double importeTotal,

        // Damos un formato específico a la fecha para el JSON
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate fechaEmision,

        // Este campo NUNCA se guardará en el JSON resultante
        @JsonIgnore String notasInternas
) {}


public class GuardadoDTO {
    public static void main(String[] args) {
        try {
            // 2. Instanciamos nuestro DTO con los datos
            FacturaDTO miFactura = new FacturaDTO(
                    "FAC-2026-001",
                    150.75,
                    LocalDate.now(),
                    "El cliente es muy impaciente" // Esto se ignorará por el @JsonIgnore
            );

            // 3. Preparamos el motor de Jackson (ObjectMapper)
            ObjectMapper mapper = new ObjectMapper();
            // Registramos este módulo para que Jackson entienda las fechas modernas (LocalDate)
            mapper.registerModule(new JavaTimeModule());

            // 4. SERIALIZACIÓN: Convertimos el Objeto a un String en formato JSON
            // Usamos 'writerWithDefaultPrettyPrinter' para que el JSON quede tabulado y bonito
            String jsonFinal = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(miFactura);

            // 5. PERSISTENCIA: Guardamos el String en el disco duro usando NIO.2
            Path rutaArchivo = Path.of("facturas", "factura_001.json");

            // Nos aseguramos de crear la carpeta "facturas" si no existe
            Files.createDirectories(rutaArchivo.getParent());

            // Escribimos el archivo
            Files.writeString(rutaArchivo, jsonFinal);

            System.out.println("✅ DTO serializado y guardado con éxito.");

            /* El archivo factura_001.json contendrá exactamente esto:
             {
               "importeTotal" : 150.75,
               "fechaEmision" : "2026-03-18",
               "id_factura" : "FAC-2026-001"
             }
             (Fíjate que 'notasInternas' ha desaparecido).
            */

        } catch (Exception e) {
            System.err.println("Error en el proceso: " + e.getMessage());
        }
    }
}