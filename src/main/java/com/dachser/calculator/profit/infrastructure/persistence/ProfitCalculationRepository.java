package com.dachser.calculator.profit.infrastructure.persistence;

import com.dachser.calculator.profit.infrastructure.entity.ProfitCalculationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProfitCalculationRepository extends JpaRepository<ProfitCalculationEntity, UUID> {
}
