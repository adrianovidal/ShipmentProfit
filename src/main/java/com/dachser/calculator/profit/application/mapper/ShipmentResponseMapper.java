package com.dachser.calculator.profit.application.mapper;

import com.dachser.calculator.profit.api.shipment.dto.ShipmentResponse;
import com.dachser.calculator.profit.domain.Shipment;
import org.springframework.stereotype.Component;

@Component
public class ShipmentResponseMapper {

    public ShipmentResponse toResponse(Shipment shipment) {
        return new ShipmentResponse(
            shipment.getId(),
            shipment.getDescription(),
            shipment.getCreatedAt()
        );
    }
}
