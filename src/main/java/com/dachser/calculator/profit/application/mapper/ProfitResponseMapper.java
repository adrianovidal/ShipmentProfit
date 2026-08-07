package com.dachser.calculator.profit.application.mapper;

import com.dachser.calculator.profit.api.shipment.dto.ProfitResponse;
import com.dachser.calculator.profit.infrastructure.entity.ProfitCalculationEntity;
import org.springframework.stereotype.Component;

@Component
public class ProfitResponseMapper {

    public ProfitResponse toResponse(ProfitCalculationEntity calculation) {
        return new ProfitResponse(
            calculation.getId(),
            new ProfitResponse.Summary(calculation.getTotalIncome(),
                calculation.getTotalCost(),
                calculation.getProfit(),
                calculation.getStatus(),
                calculation.getCalculatedAt()
            )
        );
    }
}
