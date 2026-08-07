package com.dachser.calculator.profit.domain;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public class ProfitCalculation {

    private BigDecimal totalIncome;
    private BigDecimal totalCosts;
    private Instant created_at;
}
