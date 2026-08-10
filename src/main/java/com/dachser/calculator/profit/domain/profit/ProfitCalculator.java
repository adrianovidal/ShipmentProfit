package com.dachser.calculator.profit.domain.profit;

import com.dachser.calculator.profit.infrastructure.entity.ProfitCalculationEntity;
import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;
import org.springframework.stereotype.Component;

import java.time.Instant;

import static com.dachser.calculator.profit.infrastructure.entity.IncomeType.LOSS;
import static com.dachser.calculator.profit.infrastructure.entity.IncomeType.PROFIT;
import static java.math.BigDecimal.ZERO;

@Component
public class ProfitCalculator {

    public ProfitCalculationEntity calculate(ShipmentEntity shipment) {
        // Obtain all income entities and sum all the values
        var totalIncome = shipment.getTotalIncomes();

        // Obtain all costs entities and sum all the values
        var totalCost = shipment.getTotalCosts();

        var profit = totalIncome.subtract(totalCost);
        var status = profit.compareTo(ZERO) > 0 ? PROFIT : LOSS;

        // It creates a new profit calculation object, and it will be updated in subsequent calls.
        return new ProfitCalculationEntity(
            shipment.getId(),
            totalIncome,
            totalCost,
            profit,
            status,
            Instant.now()
        );
    }
}
