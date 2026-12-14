package br.com.zenon.fraud;

public class HighPerformanceMain {

    private static final String FILE_NAME = "PS_20174392719_1491204439457_log.csv";
    private static final int LIMIT = 10_000;

    void main() {

        var ingestor = new EfficientTransactionIngestor();
        var repository = new TransactionSQLRepository();

        var transactions = ingestor.ingestAsStream(FILE_NAME, LIMIT);


        var start = System.nanoTime();
        IO.println("Starting transactions persistence to database...");

        repository.saveAll(transactions);

        var end = System.nanoTime();
        IO.println("Finished transactions persistence to database...");

        IO.println("Ingestion to database took: " + ((end - start) / 1_000_000.0) + " ms");

    }

}
