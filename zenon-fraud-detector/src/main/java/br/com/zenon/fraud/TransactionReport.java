package br.com.zenon.fraud;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Read all lines from a file as a Stream and generate Statistics
 */
public class TransactionReport {

    private record ReportTransaction(BigDecimal amount, boolean isFraud){}

    public record Statistics(long totalTransactions, long totalFrauds, BigDecimal totalAmount){}

    public Statistics generate(String fileName){
        Path path = Path.of("data/" + fileName);

        try (Stream<String> lines = Files.lines(path)){

            return lines
                    .skip(1)
                    .map(this::parseReportTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .reduce(
                            new Statistics(0, 0, BigDecimal.ZERO),
                            (Statistics acc, ReportTransaction rt) -> {
                                return new Statistics(
                                        acc.totalTransactions + 1,
                                        acc.totalFrauds + (rt.isFraud ? 1 : 0) ,
                                        acc.totalAmount.add(rt.amount));
                            },
                            (s1, s2) -> s1
                    );

        } catch (IOException ex){
            throw new RuntimeException(ex);
        }

    }

    private Optional<ReportTransaction> parseReportTransaction(String line) {

        try {
            String[] fields = line.split(",");
            var transaction = new ReportTransaction(
                    new BigDecimal(fields[2]),
                    fields[9].equals("1")
            );
            return Optional.of(transaction);
        } catch(IllegalArgumentException ex) {
            System.err.println("Erro: " + line + " | " + ex);
            return Optional.empty();
        }

    }
}
