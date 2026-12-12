package br.com.zenon.fraud;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TransactionMapRepository implements TransactionRepository{

    private Map<String, Transaction> transactions = new HashMap<>();

    public TransactionMapRepository(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions
                .stream()
                .collect(Collectors
                        .toMap(
                                t -> t.originCustomer().name(),
                                Function.identity() // the same as t -> t
                        )
                );
    }

    @Override
    public Optional<Transaction> findByOriginName(String customerName) {
        var transactionFound = transactions.get(customerName);
        return transactionFound == null ? Optional.empty() : Optional.of(transactionFound);
    }

    @Override
    public void save(Transaction transaction) {
        transactions.putIfAbsent(transaction.originCustomer().name(), transaction);
    }
}
