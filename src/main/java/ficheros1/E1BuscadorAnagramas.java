package ficheros1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class E1BuscadorAnagramas {
    public static void main(String[] args) throws Exception {

        Path input = Path.of("archivos", "nio1", "diccionario.txt");
        Path output = Path.of("archivos", "nio1", "anagramas.txt");


        // Algoritmo: Ordenar las letras de cada palabra para crear una "clave" única
        Map<String, List<String>> anagramGroups = Files.lines(input)
                .map(String::trim) // elimina los espacios del principio y el final de palabra
                .filter(w -> !w.isEmpty()) // si la palabra no está vacía...
                // .collect - recolecta todos los elementos del flujo y los empaqueta en un map
                .collect(Collectors.groupingBy(word -> {
                    // convierte la palabra a minúsculas y guarda todas las letras en un array
                    char[] chars = word.toLowerCase().toCharArray();
                    Arrays.sort(chars);
                    return new String(chars);
                }));

        // Ordenar grupos por tamaño (descendente) y formatear
        List<String> resultLines = anagramGroups.values().stream()
                .filter(group -> group.size() > 1) // Solo grupos con anagramas
                .sorted((g1, g2) -> Integer.compare(g2.size(), g1.size()))
                .map(group -> String.join(", ", group))
                .toList();

        Files.write(output, resultLines);
        System.out.println("Anagramas procesados y guardados.");


        // VAMOS A HACER LO MISMO PERO UTILIZANDO CÓDIGO QUE NOS RESULTE MÁS FAMILIAR:
        // 1. Mapa para agrupar: la clave es la palabra ordenada, el valor es la lista de anagramas
        Map<String, List<String>> anagramGroups2 = new HashMap<>();

        try {
            // Leemos todas las líneas del archivo
            List<String> todasLasLineas = Files.readAllLines(input);

            for (String palabra : todasLasLineas) {
                String p = palabra.trim(); // Limpiamos espacios

                if (!p.isEmpty()) {
                    // --- CREAR LA CLAVE ÚNICA (Ordenar letras) ---
                    char[] chars = p.toLowerCase().toCharArray();
                    Arrays.sort(chars);
                    String clave = new String(chars);

                    // --- AGRUPAR EN EL MAPA ---
                    // Si la clave no existe, creamos una lista nueva
                    if (!anagramGroups2.containsKey(clave))
                        anagramGroups2.put(clave, new ArrayList<>());

                    // Añadimos la palabra original a la lista de esa clave
                    anagramGroups2.get(clave).add(p);
                }
            }

            // 2. Filtrar y ordenar los grupos (solo los que tienen más de una palabra)
            List<List<String>> gruposFiltrados = new ArrayList<>();
            for (List<String> grupo : anagramGroups2.values())
                if (grupo.size() > 1)
                    gruposFiltrados.add(grupo);


            // Ordenar la lista de grupos por tamaño (de mayor a menor)
            gruposFiltrados.sort((g1, g2) -> Integer.compare(g2.size(), g1.size()));

            List<String> lineasParaArchivo = new ArrayList<>();

            for (List<String> grupo : gruposFiltrados) {
                // Unimos las palabras del grupo con una coma (ej: "amor, roma")
                String lineaFormateada = String.join(", ", grupo);
                lineasParaArchivo.add(lineaFormateada);
            }

            // 3. Guardar el resultado en un archivo.
            Path output2 = Path.of("archivos", "nio1", "anagramas2.txt");
            Files.write(output2, lineasParaArchivo);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

/***
 * 1. Rendimiento de CPU y Memoria
 * El código con for e if es más directo.
 * Cuando usas Streams (el primer código), Java tiene que crear varios objetos internos para gestionar el flujo, las lambdas y los "pipelines".
 *
 * Código tradicional: Es como ir directo de A a B. No hay intermediarios.
 *
 * Streams: Es como usar una cinta transportadora. Es muy organizada y limpia, pero la máquina de la cinta consume un poquito de energía extra para arrancar y funcionar.
 *
 * 2. Legibilidad y Mantenimiento
 * Aquí es donde el código con Streams suele ganar en entornos profesionales:
 *
 * Streams: Son declarativos. Le dices a Java qué quieres hacer (filter, map, collect), no cómo hacerlo paso a paso. Una vez que aprendes a leerlos, puedes entender lo que hace el programa en un segundo.
 *
 * Tradicional: Es imperativo. Tienes que leer cada línea del for y del if para reconstruir en tu cabeza qué está pasando. Si el código crece mucho, se vuelve más difícil de seguir.
 *
 * 3. El factor "Paralelismo" (La gran ventaja de los Streams)
 * Si tu archivo de texto tuviera 10 millones de palabras, el código tradicional tardaría mucho porque solo usa un núcleo de tu procesador.
 * Con Streams, podrías cambiar .stream() por .parallelStream() y Java automáticamente repartiría el trabajo entre todos los núcleos de tu PC sin que tú tengas que programar nada complejo.
 */