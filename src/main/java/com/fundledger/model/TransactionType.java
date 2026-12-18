package com.fundledger.model;

import java.math.BigDecimal;

public enum TransactionType {

    CONTRIBUTION(1),
    INTEREST_INCOME(1),
    DISTRIBUTION(-1),
    GENERAL_EXPENSE(-1),
    MANAGEMENT_FEE(-1);

    private final int multiplier;

    TransactionType(int multiplier) {
        this.multiplier = multiplier;
    }

    public BigDecimal apply(BigDecimal amount) {
        return amount.multiply(BigDecimal.valueOf(multiplier));
    }
}
