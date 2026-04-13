package ficheros0.io;

import java.io.*;

public class E1Fusionador {

    public static void main(String[] args) {
        // Inicializamos los dos archivos que tenemos que fusionar
        // Están en rutas relativas, por tanto, tienen que estar en la raíz del proyecto.

        // Con nio ya no es necesario esto, y, en teoría con io ya tampoco, pero la forma más
        // purista de poner / o \ es usando File.separator
        File arch1 = new File("archivos" + File.separator + "io" + File.separator + "capitulo1.txt");
        File arch2 = new File("archivos" + File.separator + "io" + File.separator + "capitulo2.txt");

        File archDestino = new File("archivos" + File.separator + "io" + File.separator + "libro_completo.txt");

        // Abrimos el destino en modo escritura (fíjate que no ponemos 'true', queremos sobreescribir)
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archDestino))) {

            copiarContenido(arch1, bw);
            bw.write("\n"); // Separador visual
            copiarContenido2(arch2, bw);

            System.out.println("Archivos fusionados correctamente.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Método auxiliar para no repetir código
    private static void copiarContenido(File origen, BufferedWriter destino) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(origen))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                destino.write(linea);
                destino.newLine(); // Equivale a \n, un salto de linea
            }
        }
    }

    // Otra opción que haría lo mismo que el método anterior,
    // pero que resulta más rápido, puesto que no instancia ni un solo objeto String
    // simplemente lee y escribe bloques de caracteres en bruto usando un búfer interno
    private static void copiarContenido2(File origen, BufferedWriter destino) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(origen))) {
            br.transferTo(destino);
        }
    }

}