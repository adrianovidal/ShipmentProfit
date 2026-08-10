package com.dachser.calculator.profit.infrastructure.mapper;

import com.dachser.calculator.profit.domain.Cost;
import com.dachser.calculator.profit.infrastructure.entity.CostEntity;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class CostMapper {

    public CostEntity toEntity(Cost cost) {
        return new CostEntity(
            UUID.randomUUID(),
            cost.getShipmentId(),
            cost.getAmount(),
            cost.getAdditionalCost(),
            cost.getDescription(),
            Instant.now()
        );
    }

    public Cost toDomain(CostEntity entity) {
        return new Cost(
            entity.getId(),
            entity.getShipmentId(),
            entity.getAmount(),
            entity.getAdditionalCost(),
            entity.getDescription(),
            Instant.now()
        );
    }
}
