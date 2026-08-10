package com.dachser.calculator.profit.infrastructure.mapper;

import com.dachser.calculator.profit.infrastructure.mocks.ShipmentEntityMock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class ShipmentMapperTest {

    ShipmentMapper mapper;

    @BeforeEach
    void setup() {
        mapper = new ShipmentMapper();
    }

    @Test
    void shouldConverterToDomain() {
        var uuid = UUID.randomUUID();
        var shipment = ShipmentEntityMock.build(uuid);
        var response = mapper.toDomain(shipment);

        assertThat(response)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("id", uuid)
            .hasFieldOrPropertyWithValue("description", "Shipment description");
    }
}
