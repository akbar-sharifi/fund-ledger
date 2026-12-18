package com.fundledger.dto;

import com.fundledger.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record FundTransactionResponse(
        Long id,
        Long fundId,
        Long investorId,
        BigDecimal amount,
        TransactionType type,
        LocalDate transactionDate
) {}