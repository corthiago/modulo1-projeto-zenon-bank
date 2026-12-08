package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class TransactionIngestor {

    private int errorSize = 0;

    public List<Transaction> ingest(String fileName, int transactionsLimit) {
        Path path = Path.of("data/" + fileName);

        try {

            List<String> lines = Files.readAllLines(path);

            var transactions =  lines.stream()
                    .skip(1)
                    .limit(transactionsLimit)
                    .map(this::parseTransaction)
                    .filter(Objects::nonNull)
                    .toList();

            IO.println("Total number of errors: " + errorSize);

            return transactions;

        } catch (IOException ex){
            throw new RuntimeException(ex);
        }

    }

    private Transaction parseTransaction(String line) {

        String[] fields = line.split(",");
        Transaction transaction = null;

        try {
           transaction = new Transaction(
                    Integer.parseInt(fields[0]),
                    PaymentType.valueOf(fields[1]),
                    new BigDecimal(fields[2]),
                    new Customer(fields[3], new BigDecimal(fields[4]), new BigDecimal(fields[5])),
                    new Customer(fields[6], new BigDecimal(fields[7]), new BigDecimal(fields[8])),
                    fields[9].equals("1"),
                    fields[10].equals("1")
            );
        } catch(IllegalArgumentException ex) {
            errorSize++;
            System.err.println("Erro: " + line + " | " + ex);
        }

        return transaction;

    }

}
