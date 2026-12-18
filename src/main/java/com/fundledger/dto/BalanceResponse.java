package com.fundledger.dto;

import java.math.BigDecimal;

public record BalanceResponse(
        BigDecimal balance
) {}