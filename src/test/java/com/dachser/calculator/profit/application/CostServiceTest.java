package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.mocks.AddCostCommandMock;
import com.dachser.calculator.profit.application.mocks.CostMock;
import com.dachser.calculator.profit.domain.Cost;
import com.dachser.calculator.profit.infrastructure.mapper.CostMapper;
import com.dachser.calculator.profit.infrastructure.mocks.CostEntityMock;
import com.dachser.calculator.profit.infrastructure.mocks.ShipmentEntityMock;
import com.dachser.calculator.profit.infrastructure.persistence.CostsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.ArgumentCaptor;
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
class CostServiceTest {

    @Mock
    ShipmentService shipmentService;
    @Mock
    CostsRepository costsRepository;
    @Mock
    CostMapper costMapper;

    @InjectMocks
    CostService costService;

    UUID shipmentId;

    @BeforeEach
    void setup() {
        shipmentId = UUID.randomUUID();
    }

    @Test
    void shouldCreateAndSaveNewCost() {
        var costEntity = CostEntityMock.cost200(shipmentId);
        when(shipmentService.findById(same(shipmentId)))
            .thenReturn(ShipmentEntityMock.build(shipmentId));


        when(costMapper.toEntity(any(Cost.class)))
            .thenReturn(costEntity);
        when(costsRepository.save(same(costEntity)))
            .thenReturn(costEntity);
        when(costMapper.toDomain(same(costEntity)))
            .thenReturn(CostMock.build(shipmentId));

        var response = costService.create(AddCostCommandMock.build(shipmentId));

        verify(shipmentService).findById(shipmentId);
        verify(costsRepository).save(costEntity);

        ArgumentCaptor<Cost> captor = ArgumentCaptor.forClass(Cost.class);
        verify(costMapper).toEntity(captor.capture());

        assertThat(captor.getValue())
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("shipmentId", response.getShipmentId())
            .hasFieldOrPropertyWithValue("amount", response.getAmount())
            .hasFieldOrPropertyWithValue("description", response.getDescription());
    }
}
