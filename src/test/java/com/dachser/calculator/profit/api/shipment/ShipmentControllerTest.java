package com.dachser.calculator.profit.api.shipment;

import com.dachser.calculator.profit.api.mocks.ProfitResponseMock;
import com.dachser.calculator.profit.application.CalculateProfitService;
import com.dachser.calculator.profit.application.exception.ProfitCalculationNotFoundException;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.application.mapper.ProfitResponseMapper;
import com.dachser.calculator.profit.application.mocks.ProfitCalculationMock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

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
    CalculateProfitService calculateProfitService;
    @MockBean
    ProfitResponseMapper mapper;

    @Test
    void shouldHandleBadRequestExceptionForInvalidId() throws Exception {
        String shipmentId = "123";

        mockMvc.perform(post("/shipments/" + shipmentId + "/calculate-profit"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errorDetail.detail")
                .value("Invalid UUID string: 123"));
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
    void shouldCalculateProfit() throws Exception {
        UUID shipmentId = UUID.randomUUID();
        var entity = ProfitCalculationMock.build();
        var profitResponse = ProfitResponseMock.build(shipmentId);
        when(calculateProfitService.calc(shipmentId))
            .thenReturn(entity);
        when(mapper.toResponse(entity))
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
        var entity = ProfitCalculationMock.build();
        var profitResponse = ProfitResponseMock.build(shipmentId);
        when(calculateProfitService.findProfit(shipmentId))
            .thenReturn(entity);
        when(mapper.toResponse(entity))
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

}
