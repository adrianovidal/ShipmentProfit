package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.exception.ProfitCalculationNotFoundException;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.domain.profit.ProfitCalculator;
import com.dachser.calculator.profit.infrastructure.entity.ProfitCalculationEntity;
import com.dachser.calculator.profit.infrastructure.persistence.ProfitCalculationRepository;
import com.dachser.calculator.profit.infrastructure.persistence.ShipmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@AllArgsConstructor
@Service
public class CalculateProfitService {

    private final ShipmentRepository shipmentRepository;
    private final ProfitCalculator profitCalculator;
    private final ProfitCalculationRepository profitCalculationRepository;

    public ProfitCalculationEntity calc(UUID shipmentId) {
        // Find the shipment or throw a notFoundException
        var shipment = shipmentRepository.findById(shipmentId)
            .orElseThrow(() -> new ShipmentNotFoundException(shipmentId, "Shipment not found."));

        // Calculation the profit or loss and save the result
        var profitCalculation = profitCalculator.calculate(shipment);
        profitCalculationRepository.save(profitCalculation);
        return profitCalculation;
    }

    public ProfitCalculationEntity findProfit(UUID shipmentId) {
        return profitCalculationRepository.findById(shipmentId)
            .orElseThrow(() -> new ProfitCalculationNotFoundException(shipmentId, "Profit calculation not found."));
    }
}
