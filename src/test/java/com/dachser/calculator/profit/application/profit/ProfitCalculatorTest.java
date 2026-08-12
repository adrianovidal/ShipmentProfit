package com.dachser.calculator.profit.application.profit;

import com.dachser.calculator.profit.infrastructure.mocks.ShipmentEntityMock;
import com.dachser.calculator.profit.domain.profit.ProfitCalculator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static com.dachser.calculator.profit.infrastructure.mocks.CostEntityMock.cost1100;
import static com.dachser.calculator.profit.infrastructure.mocks.CostEntityMock.cost200;
import static com.dachser.calculator.profit.infrastructure.mocks.IncomeEntityMock.income1000;
import static com.dachser.calculator.profit.infrastructure.mocks.IncomeEntityMock.income800;
import static com.dachser.calculator.profit.infrastructure.entity.IncomeType.LOSS;
import static com.dachser.calculator.profit.infrastructure.entity.IncomeType.PROFIT;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class ProfitCalculatorTest {

    @InjectMocks
    ProfitCalculator profitCalculator;

    @Test
    void shouldCalculateProfit() {
        UUID uuid = UUID.randomUUID();
        var shipmentEntity = ShipmentEntityMock.build(uuid);

        var profitCalculationEntity = profitCalculator.calculate(shipmentEntity);

        assertThat(profitCalculationEntity)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("totalIncome", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("totalCost", new BigDecimal(250))
            .hasFieldOrPropertyWithValue("profit", new BigDecimal(750))
            .hasFieldOrPropertyWithValue("status", PROFIT);
    }

    @Test
    void shouldCalculateLoss() {
        UUID uuid = UUID.randomUUID();
        var shipmentEntity = ShipmentEntityMock.build(uuid);
        shipmentEntity.setCostEntities(List.of(cost1100(uuid)));

        var profitCalculationEntity = profitCalculator.calculate(shipmentEntity);

        assertThat(profitCalculationEntity)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("totalIncome", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("totalCost", new BigDecimal(1150))
            .hasFieldOrPropertyWithValue("profit", new BigDecimal(-150))
            .hasFieldOrPropertyWithValue("status", LOSS);
    }

    @Test
    void shouldCalculateMultiplyItems() {
        UUID uuid = UUID.randomUUID();
        var shipmentEntity = ShipmentEntityMock.build(uuid);
        var incomes = List.of(income800(uuid), income1000(uuid));
        shipmentEntity.setIncomeEntities(incomes);
        var costs = List.of(cost1100(uuid), cost200(uuid));
        shipmentEntity.setCostEntities(costs);

        var profitCalculationEntity = profitCalculator.calculate(shipmentEntity);

        assertThat(profitCalculationEntity)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("totalIncome", new BigDecimal(1800))
            .hasFieldOrPropertyWithValue("totalCost", new BigDecimal(1400))
            .hasFieldOrPropertyWithValue("profit", new BigDecimal(400))
            .hasFieldOrPropertyWithValue("status", PROFIT);
    }

    @Test
    void shouldCalculateLossWithoutIncome() {
        UUID uuid = UUID.randomUUID();
        var shipmentEntity = ShipmentEntityMock.build(uuid);
        shipmentEntity.setIncomeEntities(Collections.emptyList());

        var profitCalculationEntity = profitCalculator.calculate(shipmentEntity);

        assertThat(profitCalculationEntity)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("totalIncome", BigDecimal.ZERO)
            .hasFieldOrPropertyWithValue("totalCost", new BigDecimal(250))
            .hasFieldOrPropertyWithValue("profit", new BigDecimal(-250))
            .hasFieldOrPropertyWithValue("status", LOSS);
    }

    @Test
    void shouldCalculateProfitWithoutCosts() {
        UUID uuid = UUID.randomUUID();
        var shipmentEntity = ShipmentEntityMock.build(uuid);
        shipmentEntity.setCostEntities(Collections.emptyList());

        var profitCalculationEntity = profitCalculator.calculate(shipmentEntity);

        assertThat(profitCalculationEntity)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("totalIncome", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("totalCost", BigDecimal.ZERO)
            .hasFieldOrPropertyWithValue("profit", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("status", PROFIT);
    }
}
