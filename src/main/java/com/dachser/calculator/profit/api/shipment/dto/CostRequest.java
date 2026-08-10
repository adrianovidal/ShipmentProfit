package com.dachser.calculator.profit.api.shipment.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CostRequest(
    @NotNull
    @Positive
    BigDecimal amount,

    @Positive
    BigDecimal additionalCost,

    @Size(max = 255)
    String description
) {
}
