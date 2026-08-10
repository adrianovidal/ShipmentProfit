package com.dachser.calculator.profit.application.mapper;

import com.dachser.calculator.profit.api.shipment.dto.CostResponse;
import com.dachser.calculator.profit.domain.Cost;
import org.springframework.stereotype.Component;

@Component
public class CostResponseMapper {

    public CostResponse toResponse(Cost cos) {
        return new CostResponse(
            cos.getId(),
            cos.getShipmentId(),
            cos.getAmount(),
            cos.getDescription(),
            cos.getCreatedAt()
        );
    }
}
