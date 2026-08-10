package com.dachser.calculator.profit.api.shipment;

import com.dachser.calculator.profit.api.mocks.CostResponseMock;
import com.dachser.calculator.profit.api.mocks.IncomeResponseMock;
import com.dachser.calculator.profit.api.mocks.ProfitResponseMock;
import com.dachser.calculator.profit.api.mocks.ShipmentResponseMock;
import com.dachser.calculator.profit.application.*;
import com.dachser.calculator.profit.application.command.AddCostCommand;
import com.dachser.calculator.profit.application.command.AddIncomeCommand;
import com.dachser.calculator.profit.application.command.AddShipmentCommand;
import com.dachser.calculator.profit.application.exception.ProfitCalculationNotFoundException;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.application.mapper.CostResponseMapper;
import com.dachser.calculator.profit.application.mapper.IncomeResponseMapper;
import com.dachser.calculator.profit.application.mapper.ProfitResponseMapper;
import com.dachser.calculator.profit.application.mapper.ShipmentResponseMapper;
import com.dachser.calculator.profit.application.mocks.CostMock;
import com.dachser.calculator.profit.application.mocks.IncomeMock;
import com.dachser.calculator.profit.application.mocks.ShipmentMock;
import com.dachser.calculator.profit.domain.Shipment;
import com.dachser.calculator.profit.infrastructure.mocks.ProfitCalculationEntityMock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ShipmentController.class)
class ShipmentControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    ShipmentService shipmentService;
    @MockBean
    CalculateProfitService calculateProfitService;
    @MockBean
    IncomeService incomeService;
    @MockBean
    CostService costService;
    @MockBean
    ShipmentResponseMapper shipmentResponseMapper;
    @MockBean
    ProfitResponseMapper profitResponseMapper;
    @MockBean
    IncomeResponseMapper incomeResponseMapper;
    @MockBean
    CostResponseMapper costResponseMapper;

    @MockBean
    private ErrorLogService errorLogService;

    @Test
    void shouldHandleBadRequestExceptionForInvalidId() throws Exception {
        String shipmentId = "123";

        mockMvc.perform(post("/shipments/" + shipmentId + "/calculate-profit"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errorDetail.detail")
                .value("Failed to convert value of type 'java.lang.String' to required type 'java.util.UUID'; Invalid UUID string: 123"));
    }

    @Test
    void shouldHandleNotFoundExceptionForNotFoundShipment() throws Exception {
        UUID shipmentId = UUID.randomUUID();
        when(calculateProfitService.calc(shipmentId))
            .thenThrow(new ShipmentNotFoundException(shipmentId, "Shipment not found."));

        mockMvc.perform(post("/shipments/" + shipmentId + "/calculate-profit"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.errorDetail.detail")
                .value("Shipment not found."));
    }

    @Test
    void shouldCreateNewShipment() throws Exception {
        var command = new AddShipmentCommand(
            "Shipment description"
        );

        var uuid = UUID.randomUUID();
        Shipment shipment = ShipmentMock.build(uuid);
        when(shipmentService.save(command))
            .thenReturn(shipment);
        when(shipmentResponseMapper.toResponse(shipment))
            .thenReturn(ShipmentResponseMock.build(uuid));

        mockMvc.perform(
                post("/shipments")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            {
                                "description": "Shipment description"
                            }
                        """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").isNotEmpty())
            .andExpect(jsonPath("$.description").value("Shipment description"))
            .andExpect(jsonPath("$.createdAt").isNotEmpty());
    }

    @Test
    void shouldCalculateProfit() throws Exception {
        UUID shipmentId = UUID.randomUUID();
        var entity = ProfitCalculationEntityMock.build();
        var profitResponse = ProfitResponseMock.build(shipmentId);
        when(calculateProfitService.calc(shipmentId))
            .thenReturn(entity);
        when(profitResponseMapper.toResponse(entity))
            .thenReturn(profitResponse);

        mockMvc.perform(post("/shipments/" + shipmentId + "/calculate-profit"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.shipmentId").value(shipmentId.toString()))
            .andExpect(jsonPath("$.summary.totalIncome").value(1000))
            .andExpect(jsonPath("$.summary.totalCost").value(200))
            .andExpect(jsonPath("$.summary.profit").value(800))
            .andExpect(jsonPath("$.summary.status").value("PROFIT"))
            .andExpect(jsonPath("$.summary.calculateAt").isNotEmpty());
    }

    @Test
    void shouldHandleNotFoundExceptionForNotFoundProfitCalculation() throws Exception {
        UUID shipmentId = UUID.randomUUID();
        when(calculateProfitService.findProfit(shipmentId))
            .thenThrow(new ProfitCalculationNotFoundException(shipmentId, "Profit calculation not found."));

        mockMvc.perform(get("/shipments/" + shipmentId + "/profit"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.errorDetail.detail")
                .value("Profit calculation not found."));
    }

    @Test
    void shouldReturnTheCalculatedProfit() throws Exception {
        UUID shipmentId = UUID.randomUUID();
        var entity = ProfitCalculationEntityMock.build();
        var profitResponse = ProfitResponseMock.build(shipmentId);
        when(calculateProfitService.findProfit(shipmentId))
            .thenReturn(entity);
        when(profitResponseMapper.toResponse(entity))
            .thenReturn(profitResponse);

        mockMvc.perform(get("/shipments/" + shipmentId + "/profit"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.shipmentId").value(shipmentId.toString()))
            .andExpect(jsonPath("$.summary.totalIncome").value(1000))
            .andExpect(jsonPath("$.summary.totalCost").value(200))
            .andExpect(jsonPath("$.summary.profit").value(800))
            .andExpect(jsonPath("$.summary.status").value("PROFIT"))
            .andExpect(jsonPath("$.summary.calculateAt").isNotEmpty());
    }

    @Test
    void shouldCreateNewIncome() throws Exception {
        UUID shipmentId = UUID.randomUUID();
        var income = IncomeMock.build(shipmentId);
        var incomeResponse = IncomeResponseMock.build(shipmentId);
        var command = new AddIncomeCommand(
            shipmentId, new BigDecimal(1000), "Description test"
        );

        when(incomeService.create(command))
            .thenReturn(income);
        when(incomeResponseMapper.toResponse(income))
            .thenReturn(incomeResponse);

        mockMvc.perform(
                post("/shipments/" + shipmentId + "/income")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            {
                                "amount": 1000,
                                "description": "Description test"
                            }
                        """)
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").isNotEmpty())
            .andExpect(jsonPath("$.shipmentId").value(shipmentId.toString()))
            .andExpect(jsonPath("$.amount").value(1000))
            .andExpect(jsonPath("$.description").value("Description test"))
            .andExpect(jsonPath("$.createdAt").isNotEmpty());
    }

    @Test
    void shouldCreateNewCost() throws Exception {
        UUID shipmentId = UUID.randomUUID();
        var cost = CostMock.build(shipmentId);
        var costResponse = CostResponseMock.build(shipmentId);
        var command = new AddCostCommand(
            shipmentId, new BigDecimal(200), new BigDecimal(50), "Description test"
        );

        when(costService.create(command))
            .thenReturn(cost);
        when(costResponseMapper.toResponse(cost))
            .thenReturn(costResponse);

        mockMvc.perform(
                post("/shipments/" + shipmentId + "/cost")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                            {
                                "amount": 200,
                                "additionalCost": 50,
                                "description": "Description test"
                            }
                        """)
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").isNotEmpty())
            .andExpect(jsonPath("$.shipmentId").value(shipmentId.toString()))
            .andExpect(jsonPath("$.amount").value(200))
            .andExpect(jsonPath("$.description").value("Description test"))
            .andExpect(jsonPath("$.createdAt").isNotEmpty());
    }

}
