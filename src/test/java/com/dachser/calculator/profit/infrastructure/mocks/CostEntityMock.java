package com.dachser.calculator.profit.infrastructure.mocks;

import com.dachser.calculator.profit.infrastructure.entity.CostEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class CostEntityMock {

    public static CostEntity cost200(UUID shipmentId) {
        var cost = new CostEntity();
        cost.setId(shipmentId);
        cost.setShipmentId(shipmentId);
        cost.setAmount(new BigDecimal(200));
        cost.setAdditionalCost(new BigDecimal(50));
        cost.setCreatedAt(Instant.now());
        return cost;
    }

    public static CostEntity cost1100(UUID shipmentId) {
        var cost = cost200(shipmentId);
        cost.setAmount(new BigDecimal(1100));
        return cost;
    }
}
