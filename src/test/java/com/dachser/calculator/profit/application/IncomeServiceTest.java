package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.application.mocks.AddIncomeCommandMock;
import com.dachser.calculator.profit.domain.Income;
import com.dachser.calculator.profit.infrastructure.entity.IncomeEntity;
import com.dachser.calculator.profit.infrastructure.mapper.IncomeMapper;
import com.dachser.calculator.profit.infrastructure.mocks.IncomeEntityMock;
import com.dachser.calculator.profit.infrastructure.mocks.ShipmentEntityMock;
import com.dachser.calculator.profit.infrastructure.persistence.IncomeRepository;
import com.dachser.calculator.profit.infrastructure.persistence.ShipmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class IncomeServiceTest {

    @Mock
    ShipmentRepository shipmentRepository;
    @Mock
    IncomeRepository incomeRepository;
    @Mock
    IncomeMapper incomeMapper;

    @InjectMocks
    IncomeService incomeService;

    @Captor
    private ArgumentCaptor<Income> captor;

    UUID shipmentId;

    @BeforeEach
    void setup() {
        shipmentId = UUID.randomUUID();
    }

    @Test
    void shouldThrowException() {
        when(shipmentRepository.findById(same(shipmentId)))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> incomeService.create(AddIncomeCommandMock.build(shipmentId)))
            .isInstanceOf(ShipmentNotFoundException.class);

        verify(shipmentRepository).findById(shipmentId);
        verify(incomeMapper, never()).toEntity(any());
        verify(incomeRepository, never()).save(any());
    }

    @Test
    void shouldCreateAndSaveNewIncome() {
        IncomeEntity incomeEntity = IncomeEntityMock.income1000(shipmentId);
        when(shipmentRepository.findById(same(shipmentId)))
            .thenReturn(Optional.of(ShipmentEntityMock.build(shipmentId)));


        when(incomeMapper.toEntity(any(Income.class)))
            .thenReturn(incomeEntity);
        when(incomeRepository.save(same(incomeEntity)))
            .thenReturn(incomeEntity);

        incomeService.create(AddIncomeCommandMock.build(shipmentId));

        verify(shipmentRepository).findById(shipmentId);
        verify(incomeMapper).toEntity(captor.capture());
        verify(incomeRepository).save(incomeEntity);

        assertThat(captor.getValue())
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("shipmentId", shipmentId)
            .hasFieldOrPropertyWithValue("amount", new BigDecimal(1000))
            .hasFieldOrPropertyWithValue("description", "Description test");
    }
}
