package br.com.zenon.fraud;

/**
 * reads all lines of csv with stream with no limitation of lines
 * this strategy prevents out of memory error
 * this can be run gracefully even limiting JVM memory to 128MB -> -Xmx128m
 */
public class ReportMain {

    private static final String FILE_NAME = "PS_20174392719_1491204439457_log.csv";

    void main() {
        var transactionReport = new TransactionReport();
        var statistics = transactionReport.generate(FILE_NAME);

        IO.println("""
                Total de linhas: %d
                Total de fraudes: %d
                Valor total transacionado: %.2f
                """.formatted(statistics.totalTransactions(), statistics.totalFrauds(), statistics.totalAmount()));
    }

}
