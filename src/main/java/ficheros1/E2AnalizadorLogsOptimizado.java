package ficheros1;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class E2AnalizadorLogsOptimizado {
    public static void main(String[] args) throws Exception {
        Path logFile = Path.of("archivos", "nio1", "server.log");
        Path blacklist = Path.of("archivos", "nio1", "blacklistOptimizado.txt");

        // Regex para capturar la IP si la línea contiene " 404 "
        Pattern ipPattern = Pattern.compile("(\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}).* 404 ");

        Map<String, Long> ipFrequencies;
        try (Stream<String> stream = Files.lines(logFile)) {
            ipFrequencies = stream
                    .map(ipPattern::matcher)
                    .filter(Matcher::find)
                    .map(m -> m.group(1))
                    .collect(Collectors.groupingBy(ip -> ip, Collectors.counting()));
        }

        // Para extraer el top 5, en lugar de guadarlo en una lista normal,
        // Usamos un PriorityQueue, que mantenga siempre el MENOR en la cima...
        PriorityQueue<Map.Entry<String, Long>> top5 = new PriorityQueue<>(
                Comparator.comparingLong(Map.Entry::getValue)
        );

        // 3. Recorremos el mapa y alimentamos la cola
        for (Map.Entry<String, Long> entry : ipFrequencies.entrySet()) {
            top5.offer(entry);
            // Si la cola supera los 5 elementos, echamos al que tenga menos errores
            if (top5.size() > 5) {
                top5.poll();
            }
        }

        List<String> topIps = new ArrayList<>();
        while (!top5.isEmpty()) {
            Map.Entry<String, Long> e = top5.poll();
            topIps.add(0, e.getKey() + " (Errores: " + e.getValue() + ")"); // Insertar al principio
        }

        // Piensa, medita, por qué los saca ordenados de mayor a menor... si en la cola están al revés...
        // Piensa he dicho, no que lo pongas en la IA...

        Files.write(blacklist, topIps);
    }
}