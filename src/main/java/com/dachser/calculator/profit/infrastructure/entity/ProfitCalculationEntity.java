package com.dachser.calculator.profit.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "profit_calculation")
public class ProfitCalculationEntity {

    @Id
    private UUID id;

    @Column(name = "total_income", nullable = false, precision = 19, scale = 2)
    private BigDecimal totalIncome;

    @Column(name = "total_cost", nullable = false, precision = 19, scale = 2)
    private BigDecimal totalCost;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal profit;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private IncomeType status;

    @Column(name = "calculated_at")
    private Instant calculatedAt;
}
