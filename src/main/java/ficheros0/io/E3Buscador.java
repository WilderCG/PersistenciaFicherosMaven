package ficheros0.io;

import java.io.File;
import java.util.Scanner;

public class E3Buscador {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la ruta de la carpeta (ej. C:/): ");

        String ruta = sc.nextLine();
        System.out.print("Introduce la extensión a buscar (ej. .txt): ");

        String extension = sc.nextLine();

        File carpetaInicial = new File(ruta);

        if (carpetaInicial.exists() && carpetaInicial.isDirectory()) {
            System.out.println("Buscando...");
            buscarArchivos(carpetaInicial, extension);
            System.out.println("Búsqueda terminada.");
        } else {
            System.out.println("La ruta no existe o no es una carpeta.");
        }
        sc.close();
    }

    // Método recursivo
    private static void buscarArchivos(File directorio, String extension) {
        File[] archivos = directorio.listFiles();

        // Evitamos NullPointerException si no tenemos permisos para leer la carpeta
        if (archivos != null) {
            for (File f : archivos) {
                if (f.isDirectory()) {
                    // Si es carpeta, nos metemos dentro (recursividad)
                    buscarArchivos(f, extension);
                } else if (f.isFile() && f.getName().toLowerCase().endsWith(extension.toLowerCase())) {
                    // Si es archivo y coincide la extensión, lo imprimimos
                    System.out.println("Encontrado: " + f.getAbsolutePath());
                }
            }
        }
    }
}