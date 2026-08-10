package com.dachser.calculator.profit.infrastructure.mocks;

import com.dachser.calculator.profit.infrastructure.entity.IncomeEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class IncomeEntityMock {

    public static IncomeEntity income1000(UUID shipmentId) {
        var income = new IncomeEntity();
        income.setId(shipmentId);
        income.setShipmentId(shipmentId);
        income.setAmount(new BigDecimal(1000));
        income.setCreatedAt(Instant.now());
        return income;
    }

    public static IncomeEntity income800(UUID shipmentId) {
        var income = new IncomeEntity();
        income.setId(shipmentId);
        income.setShipmentId(shipmentId);
        income.setAmount(new BigDecimal(800));
        income.setCreatedAt(Instant.now());
        return income;
    }
}
