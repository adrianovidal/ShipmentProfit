package com.dachser.calculator.profit.application.mocks;

import com.dachser.calculator.profit.domain.Cost;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class CostMock {

    public static Cost build(UUID uuid) {
        var cost = new Cost();
        cost.setId(uuid);
        cost.setShipmentId(uuid);
        cost.setAmount(new BigDecimal(200));
        cost.setAdditionalCost(new BigDecimal(50));
        cost.setDescription("Description test");
        cost.setCreatedAt(Instant.now());
        return cost;
    }
}
