package com.fundledger.dto;

import com.fundledger.model.TransactionType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record FundTransactionRequest(
        @NotNull @Positive Long fundId,
        @NotNull @Positive Long investorId,
        @NotNull @Positive @Digits(integer = 17, fraction = 2)
        BigDecimal amount,
        @NotNull TransactionType type,
        @NotNull LocalDate transactionDate
) {}