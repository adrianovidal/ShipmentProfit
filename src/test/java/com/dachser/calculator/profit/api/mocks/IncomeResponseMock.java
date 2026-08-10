package com.dachser.calculator.profit.api.mocks;

import com.dachser.calculator.profit.api.shipment.dto.IncomeResponse;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class IncomeResponseMock {

    public static IncomeResponse build(UUID shipmentId) {
        return new IncomeResponse(
            UUID.randomUUID(),
            shipmentId,
            new BigDecimal(1000),
            "Description test",
            Instant.now()
        );
    }
}
