package com.dachser.calculator.profit.infrastructure.mocks;

import com.dachser.calculator.profit.infrastructure.entity.CostEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class CostEntityMock {

    public static CostEntity cost200(UUID shipmentId) {
        return CostEntity.builder()
            .shipmentId(shipmentId)
            .amount(new BigDecimal(200))
            .additionalCost(new BigDecimal(50))
            .createdAt(Instant.now())
            .build();
    }

    public static CostEntity cost1100(UUID shipmentId) {
        var cost = cost200(shipmentId);
        cost.setAmount(new BigDecimal(1100));
        return cost;
    }
}
