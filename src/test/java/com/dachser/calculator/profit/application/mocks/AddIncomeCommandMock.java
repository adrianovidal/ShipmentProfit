package com.dachser.calculator.profit.application.mocks;

import com.dachser.calculator.profit.application.command.AddIncomeCommand;

import java.math.BigDecimal;
import java.util.UUID;

public class AddIncomeCommandMock {

    public static AddIncomeCommand build(UUID shipmentId) {
        return new AddIncomeCommand(
            shipmentId,
            new BigDecimal(1000),
            "Description test"
        );
    }
}
