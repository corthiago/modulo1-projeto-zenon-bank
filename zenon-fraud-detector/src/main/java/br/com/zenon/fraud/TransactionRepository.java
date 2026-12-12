package br.com.zenon.fraud;

import java.util.Optional;

public interface TransactionRepository {

    Optional<Transaction> findByOriginName(String customerName);

    void save(Transaction transaction);

}
