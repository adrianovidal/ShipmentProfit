package com.dachser.calculator.profit.application.mocks;

import com.dachser.calculator.profit.application.command.AddCostCommand;

import java.math.BigDecimal;
import java.util.UUID;

public class AddCostCommandMock {

    public static AddCostCommand build(UUID shipmentId) {
        return new AddCostCommand(
            shipmentId,
            new BigDecimal(200),
            new BigDecimal(50),
            "Description test"
        );
    }
}
