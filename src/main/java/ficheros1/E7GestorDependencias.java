package ficheros1;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.*;

public class E7GestorDependencias {

    public static void main(String[] args) throws Exception {

        // Leemos el json, bla bla...
        ObjectMapper mapper = new ObjectMapper();
        Map<String, List<String>> graph = mapper.readValue(Path.of("archivos", "nio1", "packages.json").toFile(), new TypeReference<>() {});

        // Calcular los "In-Degrees" (grados de entrada)
        // En teoría de grafos, los grados de entrada es el número de flechas que apuntan a un nodo,
        // En nuestro json, los grados de entrada de core, sería cuántas librerías lo necesitan (3)
        Map<String, Integer> gradosEntrada = new HashMap<>();
        // Inicializamos todos los paquetes que aparecen en el json como llaves principales a 0...
        for (String node : graph.keySet())
            gradosEntrada.put(node, 0);

        // Recorremos todas las dependencias (los valores del json)
        // Si la encontramos, le sumamos uno a su contador... (esto ya lo habíamos visto antes, te suena?)
        for (List<String> deps : graph.values())
            for (String dep : deps)
                gradosEntrada.put(dep, gradosEntrada.getOrDefault(dep, 0) + 1);


        // Cola para nodos con In-Degree 0 (no dependen de nadie)
        // Los necesitaremos para desenredar el árbol...
        // como no dependen de nadie, los usaremos de base...
        Queue<String> queue = new LinkedList<>();
        for (Map.Entry<String, Integer> entry : gradosEntrada.entrySet())
            if (entry.getValue() == 0)
                queue.offer(entry.getKey());

        // Vamos al lío!!!
        // Creamos una lista vacía...
        List<String> buildOrder = new ArrayList<>();

        // Mientrás la cola no esté vacía... vamos tirando...
        while (!queue.isEmpty()) {
            // Cogemos el primer elemento de la cola, y lo añadimos a la lista de "ejecución"...
            String current = queue.poll();
            buildOrder.add(current);

            // Reducir In-Degree de los paquetes que dependen de 'current'
            // Como ya hemos procesado el paquete 'current', eliminaremos sus flechas...
            if (graph.containsKey(current)) {
                // Que va a ser que sí que lo contiene, pero vaya, lo comprobamos...
                // Ara nos vamos a ver a sus vecinos...
                for (String neighbor : graph.get(current)) {
                    // Y restamos una flecha a cada uno de ellos...
                    gradosEntrada.put(neighbor, gradosEntrada.get(neighbor) - 1);
                    // Si ese vecino ya no tiene flechas, entra en la cola para procesar...
                    if (gradosEntrada.get(neighbor) == 0)
                        queue.offer(neighbor);
                }
            }
        }

        // Esto detecta la dependencia circular...
        if (buildOrder.size() != gradosEntrada.size()) {
            throw new RuntimeException("Error: Se ha detectado una dependencia circular en los paquetes.");
        }

        // Invertimos porque el grafo lista {Paquete: [Dependencias]}. Construimos las dependencias primero.
        Collections.reverse(buildOrder);
        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of("archivos", "nio1", "build_order.json").toFile(), buildOrder);
        System.out.println("Orden de compilación generado exitosamente.");
    }
}