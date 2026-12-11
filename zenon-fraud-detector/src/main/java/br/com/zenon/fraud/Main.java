package br.com.zenon.fraud;

public class Main {

    private static final String FILE_NAME = "PS_20174392719_1491204439457_log.csv"; // paysim_with_bad_data.csv
    private static final int LIMIT = 100_000;

    void main() {

        var ingestor = new TransactionIngestor();
        var transactions = ingestor.ingest(FILE_NAME, LIMIT);

        // Print some transactions
        transactions.stream().limit(10).forEach(IO::println);

        // Find transaction benchmark
        IO.println("\nFind transaction benchmark. Searching...");
        var customerName = "C1868032458"; //"C1231006815"; // C12345
        // Search using List
        TransactionRepository repository = new TransactionListRepository(transactions);
        var startTimeList = System.nanoTime();
        repository.findByOriginName(customerName)
                .ifPresentOrElse(IO::println, () -> IO.println("Transaction not found for customer name " + customerName));
        IO.println("Search time with list (miliseconds): " + ((System.nanoTime() - startTimeList) / 1_000_000.0));
        // Search using map
        repository = new TransactionMapRepository(transactions);
        var startTimeMap = System.nanoTime();
        repository.findByOriginName(customerName)
                .ifPresentOrElse(IO::println, () -> IO.println("Transaction not found for customer name " + customerName));
        IO.println("Search time with map  (miliseconds): " + ((System.nanoTime() - startTimeMap) / 1_000_000.0));

        // Generate analysis
        IO.println("\nGenerating report...");
        var analyzer = new FraudAnalyzer(transactions);

        IO.println("1. Total number of frauds: ");
        IO.println(analyzer.getFraudTransactions().size());

        IO.println("2. Top Frauds with highest value:");
        var topFraudAmounts = analyzer.getTopFraudAmounts(3);
        topFraudAmounts.forEach(amount -> IO.println("- %.2f".formatted(amount)));

        IO.println("3. Top Suspicious Customers:");
        var topSuspicousCustomers = analyzer.getTopSuspiciousCustomers(5);
        topSuspicousCustomers.forEach(IO::println);

        IO.println("4. Total Loss:");
        IO.println(analyzer.getTotalLoss());

        IO.println("5. Total Frauds By Type:");
        var fraudsByType = analyzer.countFraudsByType();
        fraudsByType.forEach((type, total) -> IO.println("- %s: %d".formatted(type, total)));

    }

}
