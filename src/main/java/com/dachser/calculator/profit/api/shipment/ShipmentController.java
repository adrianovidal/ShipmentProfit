package com.dachser.calculator.profit.api.shipment;

import com.dachser.calculator.profit.api.shipment.dto.IncomeRequest;
import com.dachser.calculator.profit.api.shipment.dto.IncomeResponse;
import com.dachser.calculator.profit.api.shipment.dto.ProfitResponse;
import com.dachser.calculator.profit.application.CalculateProfitService;
import com.dachser.calculator.profit.application.IncomeService;
import com.dachser.calculator.profit.application.command.AddIncomeCommand;
import com.dachser.calculator.profit.application.mapper.IncomeResponseMapper;
import com.dachser.calculator.profit.application.mapper.ProfitResponseMapper;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/shipments")
@AllArgsConstructor
@Log4j2
public class ShipmentController {

    private final CalculateProfitService calculateProfitService;
    private final IncomeService incomeService;
    private final ProfitResponseMapper profitResponseMapper;
    private final IncomeResponseMapper incomeResponseMapper;

    @Operation(
        summary = "Calculate shipment profit",
        description = "Calculates the profit or loss for a shipment."
    )
    @PostMapping("/{id}/calculate-profit")
    public ResponseEntity<ProfitResponse> calculateProfit(@PathVariable("id") UUID id) {
        log.info("Starting a new profit or loss calculation: {}", id);
        //
        var profitCalculation = calculateProfitService.calc(id);
        // Convert the result using a mapper to ProfitResponse
        return ResponseEntity.ok(
            profitResponseMapper.toResponse(profitCalculation)
        );
    }

    @Operation(
        summary = "Obtain the shipment profit",
        description = "Obtain the profit or loss for a shipment."
    )
    @GetMapping("/{id}/profit")
    public ResponseEntity<ProfitResponse> getProfit(@PathVariable("id") UUID id) {
        log.info("Obtain the shipment profit: {}", id);
        // Returns the created ProfitCalculation or a message for 404 status
        var profitCalculation = calculateProfitService.findProfit(id);
        // Convert the result using a mapper to ProfitResponse
        return ResponseEntity.ok(
            profitResponseMapper.toResponse(profitCalculation)
        );
    }

    @PostMapping("/{id}/incomes")
    public ResponseEntity<IncomeResponse> addIncome(
        @PathVariable UUID id,
        @RequestBody IncomeRequest request
    ) {
        log.info("Creating a new income: {}", request);
        AddIncomeCommand command = new AddIncomeCommand(
            id,
            request.amount(),
            request.description()
        );

        var income = incomeService.create(command);
        return ResponseEntity.ok(
            incomeResponseMapper.toResponse(income)
        );
    }
}
