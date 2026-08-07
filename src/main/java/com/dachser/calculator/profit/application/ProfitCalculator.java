package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.infrastructure.entity.CostEntity;
import com.dachser.calculator.profit.infrastructure.entity.IncomeEntity;
import com.dachser.calculator.profit.infrastructure.entity.ProfitCalculationEntity;
import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static com.dachser.calculator.profit.infrastructure.entity.IncomeType.LOSS;
import static com.dachser.calculator.profit.infrastructure.entity.IncomeType.PROFIT;
import static java.math.BigDecimal.ZERO;

@Component
public class ProfitCalculator {

    public ProfitCalculationEntity calculate(ShipmentEntity shipment) {
        var totalIncome = shipment.getIncomeEntities()
            .stream().map(IncomeEntity::getAmount)
            .reduce(ZERO, BigDecimal::add);

        var totalCost = shipment.getCostEntities().stream()
            .map(CostEntity::getAmount)
            .reduce(ZERO, BigDecimal::add);

        var profit = totalIncome.subtract(totalCost);
        var status = profit.compareTo(ZERO) > 0 ? PROFIT : LOSS;

        return new ProfitCalculationEntity(
            UUID.randomUUID(),
            shipment,
            totalIncome,
            totalCost,
            profit,
            status,
            Instant.now()
        );
    }
}
