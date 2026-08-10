package com.dachser.calculator.profit.application.mapper;

import com.dachser.calculator.profit.api.shipment.dto.IncomeResponse;
import com.dachser.calculator.profit.domain.Income;
import org.springframework.stereotype.Component;

@Component
public class IncomeResponseMapper {

    public IncomeResponse toResponse(Income income) {
        return new IncomeResponse(
            income.getId(),
            income.getShipmentId(),
            income.getAmount(),
            income.getDescription(),
            income.getCreatedAt()
        );
    }
}
