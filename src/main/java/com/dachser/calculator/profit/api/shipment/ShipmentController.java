package com.dachser.calculator.profit.api.shipment;

import com.dachser.calculator.profit.application.CalculateProfitService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/shipments")
@AllArgsConstructor
public class ShipmentController {

    private final CalculateProfitService calculateProfitService;

    @PostMapping("/{id}/calculate-profit")
    public ResponseEntity<String> calculateProfit(@PathVariable("id") String id) {
        calculateProfitService.calc(UUID.fromString(id));
        return ResponseEntity.ok(id);
    }
}
