package com.dachser.calculator.profit.infrastructure.mocks;

import com.dachser.calculator.profit.infrastructure.entity.IncomeType;
import com.dachser.calculator.profit.infrastructure.entity.ProfitCalculationEntity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class ProfitCalculationEntityMock {

    public static ProfitCalculationEntity build() {
        var profitCalculation = new ProfitCalculationEntity();
        profitCalculation.setId(UUID.randomUUID());
        profitCalculation.setTotalIncome(new BigDecimal(1000));
        profitCalculation.setTotalCost(new BigDecimal(200));
        profitCalculation.setProfit(new BigDecimal(800));
        profitCalculation.setStatus(IncomeType.PROFIT);
        profitCalculation.setCalculatedAt(Instant.now());
        return profitCalculation;
    }
}
