package com.dachser.calculator.profit.infrastructure.mapper;

import com.dachser.calculator.profit.application.mocks.IncomeMock;
import com.dachser.calculator.profit.infrastructure.mocks.IncomeEntityMock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class IncomeMapperTest {

    IncomeMapper mapper;

    @BeforeEach
    void setup() {
        mapper = new IncomeMapper();
    }

    @Test
    void shouldConverterToEntity() {
        var uuid = UUID.randomUUID();
        var income = IncomeMock.build(uuid);
        var response = mapper.toEntity(income);

        assertThat(response)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("shipmentId", uuid)
            .hasFieldOrPropertyWithValue("amount", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("description", "Description test");
    }

    @Test
    void shouldConverterToDomain() {
        var uuid = UUID.randomUUID();
        var incomeEntity = IncomeEntityMock.income1000(uuid);
        var response = mapper.toDomain(incomeEntity);

        assertThat(response)
            .hasFieldOrPropertyWithValue("shipmentId", uuid)
            .hasFieldOrPropertyWithValue("amount", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("description", null);
    }
}
