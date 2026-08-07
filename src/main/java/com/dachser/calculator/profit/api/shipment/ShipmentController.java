package com.dachser.calculator.profit.api.shipment;

import com.dachser.calculator.profit.api.shipment.dto.ProfitResponse;
import com.dachser.calculator.profit.application.CalculateProfitService;
import com.dachser.calculator.profit.application.mapper.ProfitResponseMapper;
import com.dachser.calculator.profit.infrastructure.entity.ProfitCalculationEntity;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/shipments")
@AllArgsConstructor
public class ShipmentController {

    private final CalculateProfitService calculateProfitService;
    private final ProfitResponseMapper mapper;

    @PostMapping("/{id}/calculate-profit")
    public ResponseEntity<ProfitResponse> calculateProfit(@PathVariable("id") String id) {
        var profitCalculation = calculateProfitService.calc(UUID.fromString(id)); //Invalid UUID will run an IllegalArgumentException
        // Convert the result using a mapper to ProfitResponse
        return ResponseEntity.ok(
            mapper.toResponse(profitCalculation)
        );
    }

    @GetMapping("/{id}/profit")
    public ResponseEntity<ProfitCalculationEntity> getProfit(@PathVariable("id") String id) {
        var profitCalculation = calculateProfitService.getProfit(UUID.fromString(id));
        return ResponseEntity.ok(profitCalculation);
    }
}
