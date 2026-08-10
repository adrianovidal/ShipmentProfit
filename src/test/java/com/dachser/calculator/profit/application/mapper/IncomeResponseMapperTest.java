package com.dachser.calculator.profit.application.mapper;

import com.dachser.calculator.profit.application.mocks.IncomeMock;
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
class IncomeResponseMapperTest {

    IncomeResponseMapper mapper;

    @BeforeEach
    void setup() {
        mapper = new IncomeResponseMapper();
    }

    @Test
    void shouldConvertToInvoiceResponse() {
        var uuid = UUID.randomUUID();
        var incomeResponse = mapper.toResponse(IncomeMock.build(uuid));

        assertThat(incomeResponse)
            .hasFieldOrPropertyWithValue("id", uuid)
            .hasFieldOrPropertyWithValue("shipmentId", uuid)
            .hasFieldOrPropertyWithValue("amount", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("description", "Description test");
    }

}
