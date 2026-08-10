package com.dachser.calculator.profit.api.shipment.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record IncomeResponse(
    UUID id,
    UUID shipmentId,
    BigDecimal amount,
    String description,
    Instant createdAt
) {
}
