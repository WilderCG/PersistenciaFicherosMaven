package ficheros0.io;

import java.io.*;

public class E5Encriptador {
    public static void main(String[] args) {
        String original = "archivos/io/secreto.txt";
        String encriptado = "archivos/io/archivo_encriptado.bin";
        String desencriptado = "archivos/io/secreto_recuperado.txt";

        // Primero generamos un archivo de prueba por si no lo tenemos
        crearArchivoPrueba(original);

        System.out.println("Encriptando...");
        procesarArchivo(original, encriptado, 1); // Sumamos 1

        System.out.println("Desencriptando...");
        procesarArchivo(encriptado, desencriptado, -1); // Restamos 1

        System.out.println("Proceso completado. Revisa los archivos.");
    }

    // Método que sirve tanto para encriptar como desencriptar dependiendo del "ajuste"
    private static void procesarArchivo(String origen, String destino, int ajuste) {
        try (FileInputStream fis = new FileInputStream(origen);
             FileOutputStream fos = new FileOutputStream(destino)) {

            int byteLeido;
            // fis.read() devuelve un int (0-255). Devuelve -1 al acabar.
            while ((byteLeido = fis.read()) != -1) {
                // Modificamos el byte y lo escribimos
                fos.write(byteLeido + ajuste);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Método auxiliar rápido para que el programa funcione de primeras
    private static void crearArchivoPrueba(String nombre) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombre))) {
            bw.write("Psst... acércate: \"Si solo copias el código sin desentrañar su lógica,\n" +
                    "el compilador del examen te lanzará un error que no podrás debuguear;\n" +
                    "solo quien domina el arte de la programación sobrevive a la evaluación final.\"");
        } catch (IOException e) { e.printStackTrace(); }
    }
}