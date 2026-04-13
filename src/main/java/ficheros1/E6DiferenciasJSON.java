package ficheros1;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.*;

public class E6DiferenciasJSON {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> v1 = mapper.readValue(Path.of("archivos", "nio1", "state_v1.json").toFile(), new TypeReference<>() {});
        Map<String, Object> v2 = mapper.readValue(Path.of("archivos", "nio1", "state_v2.json").toFile(), new TypeReference<>() {});

        Map<String, String> diffResult = new HashMap<>();

        // Ya tienes trabajo... por que ando todo el rato con Map y ahora, de repente, uso Set????
        Set<String> allKeys = new HashSet<>(v1.keySet());
        allKeys.addAll(v2.keySet());

        for (String key : allKeys) {
            if (!v1.containsKey(key)) {
                diffResult.put(key, "ADDED: " + v2.get(key));
            } else if (!v2.containsKey(key)) {
                diffResult.put(key, "REMOVED");
            } else if (!v1.get(key).equals(v2.get(key))) {
                diffResult.put(key, "MODIFIED: " + v1.get(key) + " -> " + v2.get(key));
            }
        }

        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of("archivos", "nio1", "diff.json").toFile(), diffResult);
    }
}