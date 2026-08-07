package com.dachser.calculator.profit.api.mocks;

import com.dachser.calculator.profit.api.shipment.dto.ProfitResponse;
import com.dachser.calculator.profit.infrastructure.entity.IncomeType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class ProfitResponseMock {

    public static ProfitResponse build(UUID shipmentId) {
        return new ProfitResponse(
            shipmentId,
            new ProfitResponse.Summary(
                new BigDecimal(1000),
                new BigDecimal(200),
                new BigDecimal(800),
                IncomeType.PROFIT,
                Instant.now()
            )
        );
    }
}
