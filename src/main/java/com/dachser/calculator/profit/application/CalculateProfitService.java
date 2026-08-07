package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.infrastructure.persistence.ShipmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@AllArgsConstructor
@Service
public class CalculateProfitService {

    private final ShipmentRepository shipmentRepository;
    private final ProfitCalculator profitCalculator;

    public void calc(UUID shipmentId) {
        var shipment = shipmentRepository.findById(shipmentId)
            .orElseThrow(() -> new ShipmentNotFoundException(shipmentId));

        var ProfitCalculation = profitCalculator.calculate(shipment);
    }
}
