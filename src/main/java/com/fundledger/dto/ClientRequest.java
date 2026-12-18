package com.fundledger.dto;

import jakarta.validation.constraints.NotBlank;

public record ClientRequest(
        @NotBlank String name
) {}