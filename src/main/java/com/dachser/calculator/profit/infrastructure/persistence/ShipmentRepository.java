package com.dachser.calculator.profit.infrastructure.persistence;

import com.dachser.calculator.profit.infrastructure.entity.ShipmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ShipmentRepository extends JpaRepository<ShipmentEntity, UUID> {
}
