package com.dachser.calculator.profit.domain.mapper;

import com.dachser.calculator.profit.application.mapper.ProfitResponseMapper;
import com.dachser.calculator.profit.infrastructure.mocks.ProfitCalculationEntityMock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.UUID;

import static com.dachser.calculator.profit.infrastructure.entity.IncomeType.PROFIT;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class ProfitResponseMapperTest {

    ProfitResponseMapper mapper;

    @BeforeEach
    void setup() {
        mapper = new ProfitResponseMapper();
    }

    @Test
    void shouldConverter() {
        var profitCalculationEntity = ProfitCalculationEntityMock.build(UUID.randomUUID());
        var response = mapper.toResponse(profitCalculationEntity);

        assertThat(response)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("shipmentId", profitCalculationEntity.getId());

        assertThat(response.summary())
            .hasFieldOrPropertyWithValue("totalIncome", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("totalCost", new BigDecimal(200))
            .hasFieldOrPropertyWithValue("profit", new BigDecimal(800))
            .hasFieldOrPropertyWithValue("status", PROFIT);
    }
}
