package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.command.AddIncomeCommand;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.domain.Income;
import com.dachser.calculator.profit.infrastructure.mapper.IncomeMapper;
import com.dachser.calculator.profit.infrastructure.persistence.IncomeRepository;
import com.dachser.calculator.profit.infrastructure.persistence.ShipmentRepository;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Log4j2
@AllArgsConstructor
@Service
public class IncomeService {

    private final ShipmentRepository shipmentRepository;
    private final IncomeRepository incomeRepository;
    private final IncomeMapper incomeMapper;

    @Transactional
    public Income create(AddIncomeCommand command) {
        // Find the shipment or throw a notfoundexception
        var shipment = shipmentRepository.findById(command.shipmentId())
            .orElseThrow(() -> new ShipmentNotFoundException(command.shipmentId(), "Shipment not found."));

        var income = new Income(
            UUID.randomUUID(),
            shipment.getId(),
            command.amount(),
            command.description(),
            Instant.now()
        );

        var incomeEntity = incomeMapper.toEntity(income);
        incomeEntity = incomeRepository.save(incomeEntity);

        return incomeMapper.toDomain(incomeEntity);
    }
}
