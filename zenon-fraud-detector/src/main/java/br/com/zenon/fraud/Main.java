package br.com.zenon.fraud;

import java.math.BigDecimal;

public class Main {

    void main() {
        var transaction1 = new Transaction(
                1,
                PaymentType.PAYMENT,
                BigDecimal.valueOf(9839.64),
                new Customer(
                        "C1231006815",
                        BigDecimal.valueOf(170136.0),
                        BigDecimal.valueOf(160296.36)
                ),
                new Customer(
                     "M1979787155",
                      BigDecimal.valueOf(0.0),
                      BigDecimal.valueOf(0.0)
                ),
                false,
                false
        );

        var transaction2 = new Transaction(
                743,
                PaymentType.CASH_OUT,
                BigDecimal.valueOf(850002.52),
                new Customer(
                        "C1280323807",
                        BigDecimal.valueOf(850002.52),
                        BigDecimal.valueOf(0.0)
                ),
                new Customer(
                        "C873221189",
                        BigDecimal.valueOf(6510099.11),
                        BigDecimal.valueOf(7360101.63)
                ),
                true,
                false
        );

        IO.println(transaction1);
        IO.println(transaction2);
    }
}
