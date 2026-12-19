package com.devvrat.minibanking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CreateAccountRequest(@NotBlank String holderName, @PositiveOrZero @NotNull BigDecimal initialDeposit) {}
