package com.dachser.calculator.profit.application.command;

import java.math.BigDecimal;
import java.util.UUID;

public record AddCostCommand(
    UUID shipmentId,
    BigDecimal amount,
    BigDecimal additionalCost,
    String description
) {
}
