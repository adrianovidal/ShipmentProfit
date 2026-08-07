package com.dachser.calculator.profit.api.shipment.dto;

import com.dachser.calculator.profit.infrastructure.entity.IncomeType;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

// Return to the profit or loss calculation
public record ProfitResponse(UUID shipmentId, Summary summary) implements Serializable {

    public record Summary(
        BigDecimal totalIncome,
        BigDecimal totalCost,
        BigDecimal profit,
        IncomeType status,
        Instant calculateAt
    ) implements Serializable { }
}
