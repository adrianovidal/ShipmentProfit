package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.command.AddIncomeCommand;
import com.dachser.calculator.profit.domain.Income;
import com.dachser.calculator.profit.infrastructure.mapper.IncomeMapper;
import com.dachser.calculator.profit.infrastructure.persistence.IncomeRepository;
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

    private final ShipmentService shipmentService;
    private final IncomeRepository incomeRepository;
    private final IncomeMapper incomeMapper;

    @Transactional
    public Income create(AddIncomeCommand command) {
        // Find the shipment or throw a notFoundException
        var shipment = shipmentService.findById(command.shipmentId());

        var income = new Income(
            UUID.randomUUID(),
            shipment.getId(),
            command.amount(),
            command.description(),
            Instant.now()
        );

        // Mapper to create an Income entity
        var incomeEntity = incomeMapper.toEntity(income);
        incomeEntity = incomeRepository.save(incomeEntity);

        return incomeMapper.toDomain(incomeEntity);
    }
}
