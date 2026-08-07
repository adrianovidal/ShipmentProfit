package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.application.mocks.ShipmentMock;
import com.dachser.calculator.profit.infrastructure.persistence.ShipmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class CalculateProfitServiceTest {

    @Mock
    ShipmentRepository shipmentRepository;

    @InjectMocks
    CalculateProfitService calculateProfitService;

    UUID shipmentId = UUID.fromString("407acb17-e9aa-4015-93cf-b6d139d38196");

    @Test
    void shouldThrowException() {
        assertThatThrownBy(() -> calculateProfitService.calc(shipmentId))
            .isInstanceOf(ShipmentNotFoundException.class)
            .hasMessage("Não é possível processar o payload, pois o type \"type\" não é válido");
    }

    @Test
    void shouldFindAllIncomesAndCostsFromTheDataBase() {
        when(shipmentRepository.findById(same(shipmentId)))
            .thenReturn(Optional.of(ShipmentMock.build(shipmentId)));

        calculateProfitService.calc(shipmentId);

        verify(shipmentRepository).findById(same(shipmentId));
    }

}
