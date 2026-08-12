package com.dachser.calculator.profit.infrastructure.mocks;

import com.dachser.calculator.profit.infrastructure.entity.IncomeEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class IncomeEntityMock {

    public static IncomeEntity income1000(UUID shipmentId) {
        return IncomeEntity.builder()
            .shipmentId(shipmentId)
            .amount(new BigDecimal(1000))
            .createdAt(Instant.now())
            .build();
    }

    public static IncomeEntity income800(UUID shipmentId) {
        var income = income1000(shipmentId);
        income.setAmount(new BigDecimal(800));
        return income;
    }
}
