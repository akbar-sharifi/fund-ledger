package com.fundledger.dto;

import jakarta.validation.constraints.NotBlank;

public record FundRequest(
        @NotBlank String name
) {}