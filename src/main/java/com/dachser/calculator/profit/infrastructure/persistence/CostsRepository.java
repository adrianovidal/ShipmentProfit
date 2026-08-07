package com.dachser.calculator.profit.infrastructure.persistence;

import com.dachser.calculator.profit.infrastructure.entity.CostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CostsRepository extends JpaRepository<CostEntity, UUID> {
}
