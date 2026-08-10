package com.dachser.calculator.profit.application.command;

import java.math.BigDecimal;
import java.util.UUID;

public record AddIncomeCommand(
    UUID shipmentId,
    BigDecimal amount,
    String description
) {
}
