package com.devvrat.minibanking.dto;

import java.math.BigDecimal;

public record CreateAccountRequest(String holderName, BigDecimal initialDeposit) {
}
