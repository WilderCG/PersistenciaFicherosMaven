package ficheros1;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.nio.file.Path;
import java.util.Iterator;
import java.util.Map;

public class E4AplanadorJSON {
    public static void main(String[] args) throws Exception {
        // Clase base de Jackson, convierte texto a JSON y viceversa
        ObjectMapper mapper = new ObjectMapper();

        // Creamos un árbol de objetos en memoria
        JsonNode rootNode = mapper.readTree(Path.of("archivos", "nio1", "config.json").toFile());

        // Creamos un objeto json completamente vacío
        ObjectNode flatJson = mapper.createObjectNode();

        // Llamamos a nuestra propia función... tirirí...
        // Esta modificará el flatJSon... que es el que después escribiremos en archivo...
        flatten("", rootNode, flatJson);

        // Imprimimos el resultado, bonito, pretty pretty...
        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of("archivos", "nio1", "flat_config.json").toFile(), flatJson);
    }

    private static void flatten(String currentPath, JsonNode node, ObjectNode flatJson) {

        // Antes de entrar a hacer nada, comprobamos que tenemos al menos un objeto JSON...
        if (node.isObject()) {
            // Utilizaremos Iterator... why?
            // 1. porque node.fields() devuelve un Iterator, Jackson es externo, hace lo que quiere...
            // 2. Más eficiencia...
            /*
             * Si tuvieras un archivo JSON gigantesco con 50,000 campos,
             * transformar todos esos campos en una List tradicional de Java
             * requeriría crear 50,000 objetos en la memoria RAM de golpe antes de que el bucle siquiera empiece.
             * El Iterator no hace eso; solo carga en la memoria el campo exacto que estás leyendo en ese milisegundo.
             * Cuando pasas al .next(), el recolector de basura puede limpiar el anterior.
             * Es la forma más segura de procesar archivos grandes sin que tu programa se quede sin memoria.
             */

            Iterator<Map.Entry<String, JsonNode>> fields = node.fields();
            while (fields.hasNext()) {
                // Cada campo contiene una clave (String) y un valor (otro JsonNode)
                Map.Entry<String, JsonNode> field = fields.next();
                // Saca el siguiente campo del iterador para trabajar con él...
                // Si la ruta está vacía (primer nivel del json) escribimos el nombre de la clave
                // Si no, ya estamos en un segundo, tercer nivel, unimos la ruta anterior con un punto y la clave nueva...
                String newPath = currentPath.isEmpty() ? field.getKey() : currentPath + "." + field.getKey();
                // Y... RECURSIVIDAD...!!! Seguimos recorriendo el árbol!!
                flatten(newPath, field.getValue(), flatJson);
            }
        } else {
            flatJson.set(currentPath, node); // Nodo hoja // FIN DE LA RECURSIVIDAD!!!! CASO BASE...
        }
    }
}