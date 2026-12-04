package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction (
        int step,
        PaymentType type,
        BigDecimal amount,
        Customer originCustomer,
        Customer destinyCustomer,
        boolean isFraud,
        boolean isFlaggedFraud
        ) {
}
