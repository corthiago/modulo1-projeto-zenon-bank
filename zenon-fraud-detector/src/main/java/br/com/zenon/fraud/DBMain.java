package br.com.zenon.fraud;

import java.math.BigDecimal;

public class DBMain {

    private static final String FILE_NAME = "PS_20174392719_1491204439457_log.csv";
    private static final int LIMIT = 10_000;

    void main() {

        var ingestor = new TransactionIngestor();
        var transactions = ingestor.ingest(FILE_NAME, LIMIT);

        var repository = new TransactionSQLRepository();

        var start = System.nanoTime();
        IO.println("Starting transactions persistence to database...");
        transactions.forEach(repository::save);
        var end = System.nanoTime();
        IO.println("Finished transactions persistence to database...");
        IO.println("Persisting transactions to database took: " + ((end - start) / 1_000_000.0) + " ms");


        repository.findByOriginName("C1231006815")
                .ifPresentOrElse(IO::println, () -> IO.println("Transaction not found"));

        repository.findByOriginName("C12345")
                .ifPresentOrElse(IO::println, () -> IO.println("Transaction not found"));


    }

}
