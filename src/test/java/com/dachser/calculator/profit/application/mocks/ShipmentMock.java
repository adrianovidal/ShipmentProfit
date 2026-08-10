package com.dachser.calculator.profit.application.mocks;

import com.dachser.calculator.profit.domain.Shipment;

import java.time.Instant;
import java.util.UUID;

public class ShipmentMock {

    public static Shipment build(UUID uuid) {
        var shipment = new Shipment();
        shipment.setId(uuid);
        shipment.setDescription("Shipment description");
        shipment.setCreatedAt(Instant.now());
        return shipment;
    }
}
