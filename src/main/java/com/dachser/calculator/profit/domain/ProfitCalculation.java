package com.dachser.calculator.profit.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "profit_calculation")
public class ProfitCalculation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    @Column(nullable = false)
    private BigDecimal totalIncome;

    @Column(nullable = false)
    private BigDecimal totalCosts;

    @Column(nullable = false)
    private ProfitLossStatus status;

    @Column(nullable = false)
    private Instant created_at;
}
