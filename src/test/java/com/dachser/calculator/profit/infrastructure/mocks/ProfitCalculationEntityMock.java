package com.dachser.calculator.profit.infrastructure.mocks;

import com.dachser.calculator.profit.infrastructure.entity.IncomeType;
import com.dachser.calculator.profit.infrastructure.entity.ProfitCalculationEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class ProfitCalculationEntityMock {

    public static ProfitCalculationEntity build() {
        return ProfitCalculationEntity.builder()
            .totalIncome(new BigDecimal(1000))
            .totalCost(new BigDecimal(200))
            .profit(new BigDecimal(800))
            .status(IncomeType.PROFIT)
            .calculatedAt(Instant.now())
            .build();
    }

    public static ProfitCalculationEntity build(UUID shipmentId) {
        return ProfitCalculationEntity.builder()
            .id(shipmentId)
            .totalIncome(new BigDecimal(1000))
            .totalCost(new BigDecimal(200))
            .profit(new BigDecimal(800))
            .status(IncomeType.PROFIT)
            .calculatedAt(Instant.now())
            .build();
    }
}
