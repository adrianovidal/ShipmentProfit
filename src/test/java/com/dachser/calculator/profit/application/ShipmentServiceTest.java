package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.command.AddShipmentCommand;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.application.mocks.ShipmentMock;
import com.dachser.calculator.profit.domain.Shipment;
import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;
import com.dachser.calculator.profit.infrastructure.mapper.ShipmentMapper;
import com.dachser.calculator.profit.infrastructure.mocks.ShipmentEntityMock;
import com.dachser.calculator.profit.infrastructure.persistence.ShipmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.same;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class ShipmentServiceTest {

    @Mock
    ShipmentRepository shipmentRepository;
    @Mock
    ShipmentMapper shipmentMapper;

    @InjectMocks
    ShipmentService shipmentService;

    @Test
    void shouldThrowException() {
        var shipmentId = UUID.randomUUID();
        when(shipmentRepository.findById(same(shipmentId)))
            .thenReturn(Optional.empty());

        assertThatThrownBy(() -> shipmentService.findById(shipmentId))
            .isInstanceOf(ShipmentNotFoundException.class);

        verify(shipmentRepository).findById(same(shipmentId));
    }

    @Test
    void shouldReturnShipment() {
        var shipmentId = UUID.randomUUID();
        var shipmentEntity = ShipmentEntityMock.build(shipmentId);
        when(shipmentRepository.findById(same(shipmentId)))
            .thenReturn(Optional.of(shipmentEntity));

        var response = shipmentService.findById(shipmentId);

        assertThat(shipmentEntity)
            .isEqualTo(response);

        verify(shipmentRepository).findById(same(shipmentId));
    }

    @Test
    void shouldCreateNewShipment() {
        var uuid = UUID.randomUUID();
        var shipmentEntity = ShipmentEntityMock.build(uuid);
        when(shipmentMapper.toEntity(any(Shipment.class)))
            .thenReturn(shipmentEntity);
        when(shipmentRepository.save(same(shipmentEntity)))
            .thenReturn(shipmentEntity);
        when(shipmentMapper.toDomain(same(shipmentEntity)))
            .thenReturn(ShipmentMock.build(uuid));

        var command = new AddShipmentCommand(
            "Shipment description"
        );
        var response = shipmentService.save(command);

        var captor = ArgumentCaptor.forClass(ShipmentEntity.class);
        verify(shipmentMapper).toEntity(any(Shipment.class));
        verify(shipmentRepository).save(captor.capture());

        assertThat(captor.getValue())
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("description", response.getDescription());
    }
}
