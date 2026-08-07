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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "shipment_id",
        nullable = false,
        unique = true,
        foreignKey = @ForeignKey(name = "fk_profit_shipment")
    )
    private ShipmentEntity shipment;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalIncome;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal totalCost;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal profit;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private IncomeType status;

    @Column(name = "created_at")
    private Instant createdAt;
}
