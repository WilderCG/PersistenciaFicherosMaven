package ficheros1;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class E5DetectorFraude {

    // Creamos el primer record, el de cada transacción, lo que nos dice el enunciado que se guarda...
    record Transaction(String id, String userId, String type, double amount) {}

    // Lo que nos dice que guardemos...
    record SuspiciousUser(String userId, double balance, @JsonIgnore double totalWithdrawn) {}

    public static void main(String[] args) throws Exception {

        // Pues eso, la clase para trabajar con Json usando Jackson...
        ObjectMapper mapper = new ObjectMapper();

        // Creamos nuestra lista de transacciones
        List<Transaction> transactions = mapper.readValue(Path.of("archivos", "nio1", "transacciones.json").toFile(), new TypeReference<>() {});

        // Agrupar por usuario y calcular saldo y retiros totales
        Map<String, SuspiciousUser> analysis = transactions.stream()
                .collect(Collectors.toMap(
                        Transaction::userId,
                        t -> new SuspiciousUser(
                                t.userId(),
                                t.type().equals("DEPOSIT") ? t.amount() : -t.amount(),
                                t.type().equals("WITHDRAW") ? t.amount() : 0.0),
                        (u1, u2) -> new SuspiciousUser(u1.userId(), u1.balance() + u2.balance(), u1.totalWithdrawn() + u2.totalWithdrawn())
                ));
        // La última línea solo se ejecuta si el usuario concreto ya existe en el Map,
        // Si existe, suma los datos obtenidos a los ya guardados...

        // Filtrar sospechosos (>10k en retiros)
        List<SuspiciousUser> alertas = analysis.values().stream()
                .filter(u -> u.totalWithdrawn() > 10000)
                .toList();

        mapper.writerWithDefaultPrettyPrinter().writeValue(Path.of("archivos", "nio1", "alertas.json").toFile(), alertas);
    }
}