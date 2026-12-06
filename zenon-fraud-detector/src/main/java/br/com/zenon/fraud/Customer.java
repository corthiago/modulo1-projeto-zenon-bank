package br.com.zenon.fraud;

import java.math.BigDecimal;
import java.util.Objects;

public record Customer(String name,
                       BigDecimal oldBalance,
                       BigDecimal newBalance) {

    public Customer {
        Objects.requireNonNull(name);
        Objects.requireNonNull(oldBalance);
        Objects.requireNonNull(newBalance);

        if(name.isBlank()){
            throw new IllegalArgumentException("Name cannot be black");
        }

        if(oldBalance.compareTo(BigDecimal.ZERO) == -1){
            throw new IllegalArgumentException("Old Balance cannot be negative");
        }

        if(newBalance.compareTo(BigDecimal.ZERO) == -1){
            throw new IllegalArgumentException("New balance cannot be negative");
        }
    }
}
