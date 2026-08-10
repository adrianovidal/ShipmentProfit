package com.dachser.calculator.profit.api.shipment;

import com.dachser.calculator.profit.api.shipment.dto.*;
import com.dachser.calculator.profit.application.CalculateProfitService;
import com.dachser.calculator.profit.application.CostService;
import com.dachser.calculator.profit.application.IncomeService;
import com.dachser.calculator.profit.application.ShipmentService;
import com.dachser.calculator.profit.application.command.AddCostCommand;
import com.dachser.calculator.profit.application.command.AddIncomeCommand;
import com.dachser.calculator.profit.application.command.AddShipmentCommand;
import com.dachser.calculator.profit.application.mapper.CostResponseMapper;
import com.dachser.calculator.profit.application.mapper.IncomeResponseMapper;
import com.dachser.calculator.profit.application.mapper.ProfitResponseMapper;
import com.dachser.calculator.profit.application.mapper.ShipmentResponseMapper;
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

    private final ShipmentService shipmentService;
    private final CalculateProfitService calculateProfitService;
    private final IncomeService incomeService;
    private final CostService costService;
    private final ShipmentResponseMapper shipmentResponseMapper;
    private final ProfitResponseMapper profitResponseMapper;
    private final IncomeResponseMapper incomeResponseMapper;
    private final CostResponseMapper costResponseMapper;

    @Operation(
        summary = "Create a new shipment",
        description = "Create a new cost for a shipment."
    )
    @PostMapping()
    public ResponseEntity<ShipmentResponse> createShipment(
        @RequestBody ShipmentRequest request
    ) {
        log.info("Creating a new shipment: {}", request);

        var command = new AddShipmentCommand(
            request.description()
        );
        var shipment = shipmentService.save(command);
        return ResponseEntity.ok(
            shipmentResponseMapper.toResponse(shipment)
        );
    }

    @Operation(
        summary = "Calculate the shipment profit",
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

    @Operation(
        summary = "Add a new income",
        description = "Create a new profit for a shipment."
    )
    @PostMapping("/{id}/income")
    public ResponseEntity<IncomeResponse> addIncome(
        @PathVariable UUID id,
        @RequestBody IncomeRequest request
    ) {
        log.info("Creating a new income: {}", request);
        var command = new AddIncomeCommand(
            id,
            request.amount(),
            request.description()
        );

        var income = incomeService.create(command);
        return ResponseEntity.ok(
            incomeResponseMapper.toResponse(income)
        );
    }

    @Operation(
        summary = "Add a new cost",
        description = "Create a new cost for a shipment."
    )
    @PostMapping("/{id}/cost")
    public ResponseEntity<CostResponse> addCost(
        @PathVariable UUID id,
        @RequestBody CostRequest request
    ) {
        log.info("Creating a new cost: {}", request);
        var command = new AddCostCommand(
            id,
            request.amount(),
            request.additionalCost(),
            request.description()
        );

        var cost = costService.create(command);
        return ResponseEntity.ok(
            costResponseMapper.toResponse(cost)
        );
    }
}
