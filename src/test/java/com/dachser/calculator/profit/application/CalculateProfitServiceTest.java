package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.exception.ProfitCalculationNotFoundException;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.infrastructure.mocks.ProfitCalculationEntityMock;
import com.dachser.calculator.profit.infrastructure.mocks.ShipmentEntityMock;
import com.dachser.calculator.profit.domain.profit.ProfitCalculator;
import com.dachser.calculator.profit.infrastructure.persistence.ProfitCalculationRepository;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class CalculateProfitServiceTest {

    @Mock
    ShipmentRepository shipmentRepository;
    @Mock
    ProfitCalculator profitCalculator;
    @Mock
    ProfitCalculationRepository profitCalculationRepository;

    @InjectMocks
    CalculateProfitService calculateProfitService;

    UUID shipmentId = UUID.fromString("407acb17-e9aa-4015-93cf-b6d139d38196");

    @Test
    void shouldThrowException() {
        when(shipmentRepository.findById(same(shipmentId)))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> calculateProfitService.calc(shipmentId))
            .isInstanceOf(ShipmentNotFoundException.class);

        verify(shipmentRepository).findById(same(shipmentId));
        verify(profitCalculator, never()).calculate(any());
        verify(profitCalculationRepository, never()).save(any());
    }

    @Test
    void shouldFindAllIncomesAndCostsFromTheDataBase() {
        var shipmentEntity = Optional.of(ShipmentEntityMock.build(shipmentId));
        var profitCalculation = ProfitCalculationEntityMock.build();
        when(shipmentRepository.findById(same(shipmentId)))
            .thenReturn(shipmentEntity);
        when(profitCalculator.calculate(same(shipmentEntity.get())))
            .thenReturn(profitCalculation);
        when(profitCalculationRepository.save(same(profitCalculation)))
            .thenReturn(profitCalculation);

        calculateProfitService.calc(shipmentId);

        verify(shipmentRepository).findById(same(shipmentId));
        verify(profitCalculator).calculate(same(shipmentEntity.get()));
        verify(profitCalculationRepository).save(any());
    }

    @Test
    void shouldFindProfitCalculation() {
        var profitCalculation = ProfitCalculationEntityMock.build();
        when(profitCalculationRepository.findById(same(shipmentId)))
            .thenReturn(Optional.of(profitCalculation));

        var profit = calculateProfitService.findProfit(shipmentId);
        assertThat(profit)
            .isNotNull();

        verify(profitCalculationRepository).findById(any());
    }

    @Test
    void shouldThrowEmptyExceptionWhenNotFound() {
        when(profitCalculationRepository.findById(any()))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> calculateProfitService.findProfit(shipmentId))
            .isInstanceOf(ProfitCalculationNotFoundException.class);

        verify(profitCalculationRepository).findById(any());
    }
}
