package com.dachser.calculator.profit.api.shipment;

import com.dachser.calculator.profit.api.shipment.dto.RequestDTO;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipments")
@AllArgsConstructor
public class ShipmentController {

    @PostMapping("/{id}/income")
    public ResponseEntity<String> calculateProfit(
        @PathVariable("id") String id,@RequestBody RequestDTO requestDTO) {
        return ResponseEntity.ok("Success!");
    }
}
