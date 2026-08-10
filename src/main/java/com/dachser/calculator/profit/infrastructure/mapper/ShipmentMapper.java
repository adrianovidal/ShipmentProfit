package com.dachser.calculator.profit.infrastructure.mapper;

import com.dachser.calculator.profit.domain.Shipment;
import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class ShipmentMapper {

    public ShipmentEntity toEntity(Shipment shipment) {
        return ShipmentEntity.builder()
            .id(UUID.randomUUID())
            .description(shipment.getDescription())
            .createdAt(Instant.now())
            .build();
    }

    public Shipment toDomain(ShipmentEntity entity) {
        return new Shipment(
            entity.getId(),
            entity.getDescription(),
            entity.getCreatedAt()
        );
    }
}
