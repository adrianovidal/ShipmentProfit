package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.command.AddShipmentCommand;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.domain.Shipment;
import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;
import com.dachser.calculator.profit.infrastructure.mapper.ShipmentMapper;
import com.dachser.calculator.profit.infrastructure.persistence.ShipmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@AllArgsConstructor
@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final ShipmentMapper shipmentMapper;

    public ShipmentEntity findById(UUID id) {
        // Find the shipment or throw a notFoundException
        return shipmentRepository.findById(id)
            .orElseThrow(() -> new ShipmentNotFoundException(id, "Shipment not found."));
    }

    public Shipment save(AddShipmentCommand command) {
        // Create a new shipment
        var shipment = new Shipment();
        shipment.setDescription(command.description());

        var shipmentEntity = shipmentMapper.toEntity(shipment);

        // Mapper to create a shipment entity
        shipmentEntity = shipmentRepository.save(shipmentEntity);
        return shipmentMapper.toDomain(shipmentEntity);
    }
}
