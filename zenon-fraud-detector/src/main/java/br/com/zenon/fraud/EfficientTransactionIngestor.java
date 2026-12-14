package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class EfficientTransactionIngestor {

    private int errorSize = 0;

    public List<Transaction> ingestAsStream(String fileName, int transactionsLimit) {
        Path path = Path.of("data/" + fileName);

        try (Stream<String> lines = Files.lines(path)){

            var transactions =  lines
                    .skip(1)
                    .limit(transactionsLimit)
                    .map(this::parseTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();

            IO.println("Total number of errors: " + errorSize);

            return transactions;

        } catch (IOException ex){
            throw new RuntimeException(ex);
        }

    }

    private Optional<Transaction> parseTransaction(String line) {

        try {
            String[] fields = line.split(",");

            var transaction = new Transaction(
                    Integer.parseInt(fields[0]),
                    PaymentType.valueOf(fields[1]),
                    new BigDecimal(fields[2]),
                    new Customer(fields[3], new BigDecimal(fields[4]), new BigDecimal(fields[5])),
                    new Customer(fields[6], new BigDecimal(fields[7]), new BigDecimal(fields[8])),
                    fields[9].equals("1"),
                    fields[10].equals("1"));

            return Optional.of(transaction);

        } catch(IllegalArgumentException ex) {
            errorSize++;
            System.err.println("Erro: " + line + " | " + ex);
            return Optional.empty();
        }
    }
}
