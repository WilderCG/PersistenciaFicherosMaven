package ficheros0.io;

import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Random;
import java.util.stream.Stream;

public class PersistenciaMasiva {

    public static void main(String[] args) {
        Path rutaLogs = Path.of("servidor_historico.log");

        // --- FASE 1: GENERACIÓN DEL ARCHIVO GIGANTE ---
        System.out.println("Generando archivo de logs masivo... (Esto tomará un par de segundos)");
        generarDatosDePrueba(rutaLogs);

        // Comprobamos cuánto ocupa realmente en el disco para demostrárselo a los alumnos
        try {
            long bytes = Files.size(rutaLogs);
            long megabytes = bytes / (1024 * 1024);
            System.out.println("Archivo generado con éxito. Tamaño en disco: " + megabytes + " MB\n");
        } catch (Exception e) {
            System.out.println("No se pudo calcular el tamaño.");
        }

        // --- FASE 2: PROCESAMIENTO EFICIENTE (El código original) ---
        System.out.println("Buscando los primeros 5 errores críticos entre medio millón de líneas:");

        long tiempoInicio = System.currentTimeMillis();

        // El try-with-resources asegura que el archivo se cierre al terminar de leer
        try (Stream<String> lineas = Files.lines(rutaLogs)) {

            lineas
                    .filter(linea -> linea.contains("[CRITICAL]")) // Filtramos
                    .limit(5)                                      // Nos quedamos con los 5 primeros
                    .forEach(System.out::println);                 // Imprimimos

        } catch (Exception e) {
            System.err.println("No se pudo procesar el archivo gigante.");
        }

        long tiempoFin = System.currentTimeMillis();
        System.out.println("Búsqueda completada en " + (tiempoFin - tiempoInicio) + " milisegundos.");
    }

    /**
     * Método auxiliar para generar 500,000 líneas de log aleatorias.
     */
    private static void generarDatosDePrueba(Path ruta) {
        String[] nivelesCriticos = {"[INFO]", "[WARNING]", "[DEBUG]", "[CRITICAL]"};
        Random random = new Random();

        // Usamos un BufferedWriter. Mantiene el "tubo" abierto y va soltando bloques de datos
        // de forma ultra eficiente.
        try (BufferedWriter writer = Files.newBufferedWriter(
                ruta,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING)) { // Si ya existe de una ejecución anterior, lo vacía primero

            for (int i = 1; i <= 500_000; i++) {
                // Elegimos un nivel de alerta al azar
                String nivel = nivelesCriticos[random.nextInt(nivelesCriticos.length)];

                // Construimos la línea falsa
                String lineaLog = "2026-03-19T08:15:00 " + nivel + " - Evento de sistema registrado en el proceso #" + i;

                writer.write(lineaLog);
                writer.newLine(); // Salto de línea
            }

        } catch (Exception e) {
            System.err.println("Error al intentar escribir los datos masivos: " + e.getMessage());
        }
    }
}