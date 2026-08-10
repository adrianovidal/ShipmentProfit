package com.dachser.calculator.profit.api.mocks;

import com.dachser.calculator.profit.api.shipment.dto.CostResponse;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class CostResponseMock {

    public static CostResponse build(UUID shipmentId) {
        return new CostResponse(
            UUID.randomUUID(),
            shipmentId,
            new BigDecimal(200),
            "Description test",
            Instant.now()
        );
    }
}
