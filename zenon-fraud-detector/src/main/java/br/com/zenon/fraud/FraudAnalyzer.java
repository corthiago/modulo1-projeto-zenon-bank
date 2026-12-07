package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class FraudAnalyzer {

    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    public List<Transaction> getFraudTransactions() {
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .toList();
    }

    public List<BigDecimal> getTopFraudAmounts(int topSize) {
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(topSize)
                .map(Transaction::amount)
                .toList();
    }

    public List<String> getTopSuspiciousCustomers(int topSize) {
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(t -> t.originCustomer().name())
                .distinct()
                .limit(topSize)
                .toList();
    }

    public BigDecimal getTotalLoss(){
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


    public Map<PaymentType, Long> countFraudsByType() {
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
    }
}
