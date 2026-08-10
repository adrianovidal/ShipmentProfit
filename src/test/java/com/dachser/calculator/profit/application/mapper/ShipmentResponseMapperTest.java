package com.dachser.calculator.profit.application.mapper;

import com.dachser.calculator.profit.application.mocks.ShipmentMock;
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
class ShipmentResponseMapperTest {

    ShipmentResponseMapper mapper;

    @BeforeEach
    void setup() {
        mapper = new ShipmentResponseMapper();
    }

    @Test
    void shouldConvertToInvoiceResponse() {
        var uuid = UUID.randomUUID();
        var costResponse = mapper.toResponse(ShipmentMock.build(uuid));

        assertThat(costResponse)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("id", uuid);
    }
}
