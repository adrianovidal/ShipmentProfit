package com.dachser.calculator.profit.infrastructure.mocks;

import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class ShipmentEntityMock {

    public static ShipmentEntity build(UUID uuid) {
        var shipment = new ShipmentEntity();
        shipment.setId(uuid);
        shipment.setIncomeEntities(List.of(IncomeEntityMock.income1000(uuid)));
        shipment.setCostEntities(List.of(CostEntityMock.cost200(uuid)));
        shipment.setDescription("Shipment description");
        shipment.setCreatedAt(Instant.now());
        return shipment;
    }
}
