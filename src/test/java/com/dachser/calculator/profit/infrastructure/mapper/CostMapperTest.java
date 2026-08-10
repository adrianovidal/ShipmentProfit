package com.dachser.calculator.profit.infrastructure.mapper;

import com.dachser.calculator.profit.application.mocks.CostMock;
import com.dachser.calculator.profit.infrastructure.mocks.CostEntityMock;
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
class CostMapperTest {

    CostMapper mapper;

    @BeforeEach
    void setup() {
        mapper = new CostMapper();
    }

    @Test
    void shouldConverterToEntity() {
        var uuid = UUID.randomUUID();
        var cost = CostMock.build(uuid);
        var response = mapper.toEntity(cost);

        assertThat(response)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("shipmentId", uuid)
            .hasFieldOrPropertyWithValue("amount", new BigDecimal(200))
            .hasFieldOrPropertyWithValue("additionalCost", new BigDecimal(50))
            .hasFieldOrPropertyWithValue("description", "Description test");
    }

    @Test
    void shouldConverterToDomain() {
        var uuid = UUID.randomUUID();
        var costEntity = CostEntityMock.cost200(uuid);
        var response = mapper.toDomain(costEntity);

        assertThat(response)
            .hasFieldOrPropertyWithValue("shipmentId", uuid)
            .hasFieldOrPropertyWithValue("amount", new BigDecimal(200))
            .hasFieldOrPropertyWithValue("additionalCost", new BigDecimal(50))
            .hasFieldOrPropertyWithValue("description", null);
    }
}
