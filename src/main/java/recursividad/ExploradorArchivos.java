package recursividad;

import java.io.File;
import java.util.Scanner;

public class ExploradorArchivos {

    /**
     Aquí es donde la recursividad brilla de verdad en el mundo laboral.
     Imagina que tienes una carpeta que dentro tiene archivos y otras carpetas,
     y esas carpetas tienen más carpetas...
     Un bucle for se vuelve loco intentando leer todo eso porque no sabemos cuántos niveles de profundidad hay.
     ¡Vamos a crear un virus informático bueno!
     Un programa que lea una carpeta y cuente absolutamente todos los archivos que hay dentro,
     sin importar lo escondidos que estén en subcarpetas.

     Pistas:
        Tenéis que importar java.io.File.
        Usad el método .listFiles() para sacar un array con lo que hay dentro de una carpeta.
        El Caso Base: Si el elemento es un archivo (.isFile()), cuenta como 1.
        El Paso Recursivo: Si el elemento es una carpeta (.isDirectory()),
            tenéis que llamar a vuestra función recursiva para que entre ahí dentro y sume lo que encuentre.
    **/

    public static void main(String[] args) {
        // Vamos a pedir la ruta al usuario
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la ruta que quieres explorar: ");
        String rutaCarpeta = sc.nextLine();

        File directorioRaiz = new File(rutaCarpeta);

        System.out.println("Iniciando el escaneo en: " + directorioRaiz.getAbsolutePath());

        int totalArchivos = contarArchivos(directorioRaiz);

        System.out.println("¡Escaneo completado!");
        System.out.println("Se han encontrado un total de " + totalArchivos + " archivos.");
    }

    /**
     * Función recursiva que cuenta todos los archivos dentro de un directorio y sus subdirectorios.
     */
    public static int contarArchivos(File elemento) {
        // Control de seguridad por si el elemento no existe
        if (elemento == null || !elemento.exists()) {
            return 0;
        }

        // CASO BASE: Si es un archivo, devolvemos 1...
        // esto acabará la recursividad en cada carpeta de los extremos de la rama del árbol.
        if (elemento.isFile()) {
            return 1;
        }

        // PASO RECURSIVO: Si es un directorio, exploramos su interior
        int contadorTotal = 0;

        if (elemento.isDirectory()) {
            File[] contenido = elemento.listFiles();

            // listFiles() devuelve null si la carpeta está vacía o si el sistema operativo no nos da permisos de lectura
            if (contenido != null) {
                for (File hijo : contenido) {
                    // ¡Aquí ocurre la magia! Nos llamamos a nosotros mismos
                    // para procesar cada elemento que hay dentro de la carpeta.
                    contadorTotal += contarArchivos(hijo);
                }
            }
        }

        return contadorTotal;
    }
}
