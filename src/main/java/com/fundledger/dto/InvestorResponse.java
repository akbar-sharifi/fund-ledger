package com.fundledger.dto;

public record InvestorResponse(
        Long id,
        String name,
        String email,
        Long clientId
) {}