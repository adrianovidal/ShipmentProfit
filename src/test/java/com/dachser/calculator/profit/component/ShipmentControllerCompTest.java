package com.dachser.calculator.profit.component;

import com.dachser.calculator.profit.api.shipment.ShipmentController;
import com.dachser.calculator.profit.application.CalculateProfitService;
import com.dachser.calculator.profit.util.container.AbstractContainer;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ActiveProfiles("comp-test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ShipmentControllerCompTest extends AbstractContainer {

    @Autowired
    private ShipmentController shipmentController;

    @Autowired
    private CalculateProfitService calculateProfitService;

    @Test
    @Transactional
    void shouldCalculateShipmentProfit() {
        final var uuid = UUID.fromString("58099b10-28ed-4562-a640-9b8bd6c8cac2");

        var shipmentResponse = shipmentController.calculateProfit(uuid);

        var profitCalculation = calculateProfitService.findProfit(uuid);

        var shipment = shipmentResponse.getBody();

        assertNotNull(shipment);

        assertEquals(shipment.shipmentId(), profitCalculation.getId());

        var summary = shipment.summary();
        assertEquals(summary.profit(), profitCalculation.getTotalIncome().subtract(profitCalculation.getTotalCost()));
        assertEquals(summary.totalIncome(), profitCalculation.getTotalIncome());
        assertEquals(summary.totalCost(), profitCalculation.getTotalCost());
        assertEquals(summary.status(), profitCalculation.getStatus());
        assertEquals(summary.calculateAt(), profitCalculation.getCalculatedAt());
    }
}
