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
@Table(name = "cost")
public class CostEntity {

    @Id
    private UUID id;

    @Column(name = "shipment_id", nullable = false)
    private UUID shipmentId;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(name = "additional_cost")
    private BigDecimal additionalCost;

    @Column
    private String description;

    @Column(name = "created_at")
    private Instant createdAt;
}
