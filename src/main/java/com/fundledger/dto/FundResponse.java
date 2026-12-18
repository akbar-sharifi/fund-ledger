package com.fundledger.dto;

public record FundResponse(
        Long id,
        String name,
        Long clientId
) {}