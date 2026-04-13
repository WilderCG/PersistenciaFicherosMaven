package ficheros0.nio;

import java.nio.file.*;
import java.io.IOException;
import java.nio.file.attribute.BasicFileAttributes;

public class E14 {
    public static void main(String[] args) throws IOException {
        Path raizActual = Path.of("/").toAbsolutePath().getRoot();

        // Mola mogollón, lo dicho en el enunciado, usa la IA valiente!
        try {
            Files.walkFileTree(raizActual, new SimpleFileVisitor<Path>() {
                @Override
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                    if (file.toString().endsWith(".json")) {
                        System.out.println("Encontrado: " + file.toAbsolutePath());
                    }
                    return FileVisitResult.CONTINUE;
                }

                @Override
                public FileVisitResult visitFileFailed(Path file, IOException exc) {
                    // Si no tenemos permiso (AccessDeniedException), imprimimos un aviso
                    // y usamos SKIP_SUBTREE para que no intente entrar y siga buscando fuera.
                    System.err.println("Aviso: Saltando carpeta protegida -> " + file);
                    return FileVisitResult.SKIP_SUBTREE;
                }
            });

        } catch (IOException e) {
            System.err.println("Error al analizar el disco: " + e.getMessage());
        }
    }
}