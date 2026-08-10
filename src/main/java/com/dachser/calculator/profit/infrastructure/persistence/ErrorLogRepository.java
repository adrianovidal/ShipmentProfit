package com.dachser.calculator.profit.infrastructure.persistence;

import com.dachser.calculator.profit.infrastructure.entity.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ErrorLogRepository extends JpaRepository<ErrorLog, UUID> {
}
