package com.dachser.calculator.profit.infrastructure.mapper;

import com.dachser.calculator.profit.domain.Income;
import com.dachser.calculator.profit.infrastructure.entity.IncomeEntity;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class IncomeMapper {

    public IncomeEntity toEntity(Income income) {
        return new IncomeEntity(
            UUID.randomUUID(),
            income.getShipmentId(),
            income.getAmount(),
            income.getDescription(),
            Instant.now()
        );
    }

    public Income toDomain(IncomeEntity entity) {
        return new Income(
            entity.getId(),
            entity.getShipmentId(),
            entity.getAmount(),
            entity.getDescription(),
            Instant.now()
        );
    }
}
