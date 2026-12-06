package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Objects;

public record Transaction (
        int step,
        PaymentType type,
        BigDecimal amount,
        Customer originCustomer,
        Customer destinyCustomer,
        boolean isFraud,
        boolean isFlaggedFraud
) {

    public Transaction {
        Objects.requireNonNull(step, "Step cannot be null");
        Objects.requireNonNull(type, "Payment Type cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(originCustomer);
        Objects.requireNonNull(destinyCustomer);
        Objects.requireNonNull(isFraud, "IsFraud cannot be null");
        Objects.requireNonNull(isFlaggedFraud, "IsFlaggedFraud cannot be null");

        if(step <= 0 ){
            throw new IllegalArgumentException("Amount must be bigger than zero");
        }

        if(!Arrays.asList(PaymentType.values()).contains(type)){
            throw new IllegalArgumentException("Invalid Payment type");
        }

        if(amount.compareTo(BigDecimal.ZERO) == -1) {
            throw new IllegalArgumentException("Amount must be bigger than zero");
        }
    }
}
