package ficheros1;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class E2AnalizadorLogs {
    public static void main(String[] args) throws Exception {
        Path logFile = Path.of("archivos", "nio1", "server.log");
        Path blacklist = Path.of("archivos", "nio1", "blacklist.txt");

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

        // Extraer el Top 5
        List<String> topIps = ipFrequencies.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(e -> e.getKey() + " (Errores: " + e.getValue() + ")")
                .toList();

        Files.write(blacklist, topIps);
    }
}