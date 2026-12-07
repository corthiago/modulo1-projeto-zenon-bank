package br.com.zenon.fraud;

public class Main {

    private static final String TRANSACTIONS_FILE_NAME = "PS_20174392719_1491204439457_log.csv"; // paysim_with_bad_data.csv
    private static final int TRANSACTIONS_LIMIT = 50_000;

    void main() {

        var ingestor = new TransactionIngestor();
        var transactions = ingestor.ingest(TRANSACTIONS_FILE_NAME, TRANSACTIONS_LIMIT);

        // Print some transactions
        transactions.stream().limit(10).forEach(IO::println);

        // Generate report
        IO.println("Generating report...");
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
