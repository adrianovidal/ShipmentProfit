package com.dachser.calculator.profit.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "profit_calculation")
public class ProfitCalculationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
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
