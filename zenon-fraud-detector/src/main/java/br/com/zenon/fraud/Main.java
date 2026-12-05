package br.com.zenon.fraud;

public class Main {

    void main() {

        var ingestor = new TransactionIngestor();

        var transactions = ingestor.ingest("data/transactions-log.csv");

        transactions.stream().limit(10).forEach(IO::println);

    }

}
