package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.mocks.AddIncomeCommandMock;
import com.dachser.calculator.profit.application.mocks.IncomeMock;
import com.dachser.calculator.profit.domain.Income;
import com.dachser.calculator.profit.infrastructure.entity.IncomeEntity;
import com.dachser.calculator.profit.infrastructure.mapper.IncomeMapper;
import com.dachser.calculator.profit.infrastructure.mocks.IncomeEntityMock;
import com.dachser.calculator.profit.infrastructure.mocks.ShipmentEntityMock;
import com.dachser.calculator.profit.infrastructure.persistence.IncomeRepository;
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

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class IncomeServiceTest {

    @Mock
    ShipmentService shipmentService;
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
    void shouldCreateAndSaveNewIncome() {
        IncomeEntity incomeEntity = IncomeEntityMock.income1000(shipmentId);
        when(shipmentService.findById(same(shipmentId)))
            .thenReturn(ShipmentEntityMock.build(shipmentId));


        when(incomeMapper.toEntity(any(Income.class)))
            .thenReturn(incomeEntity);
        when(incomeRepository.save(same(incomeEntity)))
            .thenReturn(incomeEntity);
        when(incomeMapper.toDomain(same(incomeEntity)))
            .thenReturn(IncomeMock.build(shipmentId));

        var response = incomeService.create(AddIncomeCommandMock.build(shipmentId));

        verify(shipmentService).findById(shipmentId);
        verify(incomeMapper).toEntity(captor.capture());
        verify(incomeRepository).save(incomeEntity);

        assertThat(captor.getValue())
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("shipmentId", response.getShipmentId())
            .hasFieldOrPropertyWithValue("amount", response.getAmount())
            .hasFieldOrPropertyWithValue("description", response.getDescription());
    }
}
