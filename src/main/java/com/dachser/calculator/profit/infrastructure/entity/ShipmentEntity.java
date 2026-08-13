package com.dachser.calculator.profit.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static java.math.BigDecimal.ZERO;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "shipment")
public class ShipmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private String description;

    @OneToMany(
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    @JoinColumn(name = "shipment_id")
    private List<IncomeEntity> incomeEntities = new ArrayList<>();

    @OneToMany(
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    @JoinColumn(name = "shipment_id")
    private List<CostEntity> costEntities = new ArrayList<>();

    @Column(name = "created_at")
    private Instant createdAt;

    public BigDecimal getTotalIncomes() {
        return this.getIncomeEntities()
            .stream().map(IncomeEntity::getAmount)
            .reduce(ZERO, BigDecimal::add);
    }

    public BigDecimal getTotalCosts() {
        return this.getCostEntities().stream()
            .map(cost -> {
                var additional = cost.getAdditionalCost() == null ? ZERO : cost.getAdditionalCost();
                return cost.getAmount().add(additional);
            })
            .reduce(ZERO, BigDecimal::add);
    }

}
