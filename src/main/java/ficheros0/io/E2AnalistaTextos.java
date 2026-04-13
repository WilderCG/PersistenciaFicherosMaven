package ficheros0.io;

import java.io.*;

public class E2AnalistaTextos {

    public static void main(String[] args) {

        // Utilizamos ruta relativa...
        File archivo = new File("archivos/io/articulo.txt");

        // Inicializamos los contadores a 0.
        int numLineas = 0, numPalabras = 0, numCaracteres = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // fácil, sumamos línea a línea
                numLineas++;
                // Tendremos tantos caracteres como el tamaño de la línea
                numCaracteres += linea.length();

                // Si la línea no está vacía, contamos las palabras
                if (!linea.trim().isEmpty()) {
                    // \\s+ significa "uno o más espacios/tabuladores"
                    String[] palabras = linea.trim().split("\\s+");
                    numPalabras += palabras.length;
                }
            }

            // No necesita mucha explicación, es easy ;)

            System.out.println("INFORME DEL TEXTO:");
            System.out.println("Líneas (7): " + numLineas);
            System.out.println("Palabras (900): " + numPalabras);
            System.out.println("Caracteres (sin saltos - 5125): " + numCaracteres);

        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        }
    }
}