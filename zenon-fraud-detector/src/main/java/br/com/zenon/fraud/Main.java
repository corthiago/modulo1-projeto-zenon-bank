package br.com.zenon.fraud;

public class Main {

    void main() {

        var ingestor = new TransactionIngestor();

        var transactions = ingestor.ingest("data/PS_20174392719_1491204439457_log.csv");
//        var transactions = ingestor.ingest("data/paysim_with_bad_data.csv");

        transactions.stream().limit(10).forEach(IO::println);

    }

}
