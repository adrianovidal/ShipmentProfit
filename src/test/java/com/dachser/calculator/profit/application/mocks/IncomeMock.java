package com.dachser.calculator.profit.application.mocks;

import com.dachser.calculator.profit.domain.Income;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class IncomeMock {

    public static Income build(UUID uuid) {
        var income = new Income();
        income.setId(uuid);
        income.setShipmentId(uuid);
        income.setAmount(new BigDecimal(1000));
        income.setDescription("Description test");
        income.setCreatedAt(Instant.now());
        return income;
    }
}
