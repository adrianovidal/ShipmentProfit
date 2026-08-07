package com.dachser.calculator.profit.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "shipment")
public class ShipmentEntity {

    @Id
    private UUID id;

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
}
