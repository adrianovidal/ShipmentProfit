package com.dachser.calculator.profit.api.mocks;

import com.dachser.calculator.profit.api.shipment.dto.ShipmentResponse;

import java.time.Instant;
import java.util.UUID;

public class ShipmentResponseMock {

    public static ShipmentResponse build(UUID shipmentId) {
        return new ShipmentResponse(
            shipmentId,
            "Shipment description",
            Instant.now()
        );
    }
}
