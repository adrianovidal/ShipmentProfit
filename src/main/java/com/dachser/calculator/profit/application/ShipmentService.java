package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;
import com.dachser.calculator.profit.infrastructure.persistence.ShipmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@AllArgsConstructor
@Service
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;

    public ShipmentEntity findById(UUID id) {
        // Find the shipment or throw a notFoundException
        return shipmentRepository.findById(id)
            .orElseThrow(() -> new ShipmentNotFoundException(id, "Shipment not found."));
    }
}
