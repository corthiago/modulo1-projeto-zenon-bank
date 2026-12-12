package br.com.zenon.fraud;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository{

    private final List<Transaction> transactions;

    public TransactionListRepository(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    @Override
    public Optional<Transaction> findByOriginName(String customerName){
        return transactions
                    .stream()
                    .filter(t -> t.originCustomer().name().equalsIgnoreCase(customerName))
                    .findFirst();
    }

    @Override
    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

}
