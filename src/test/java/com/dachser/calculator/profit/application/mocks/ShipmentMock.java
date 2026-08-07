package com.dachser.calculator.profit.application.mocks;

import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;

import java.util.List;
import java.util.UUID;

public class ShipmentMock {

    public static ShipmentEntity build(UUID uuid) {
        var shipment = new ShipmentEntity();
        shipment.setId(uuid);
        shipment.setIncomeEntities(List.of(IncomeMock.income1000(uuid)));
        shipment.setCostEntities(List.of(CostMock.cost200(uuid)));
        return shipment;
    }
}
