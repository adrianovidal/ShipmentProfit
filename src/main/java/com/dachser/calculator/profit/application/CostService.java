package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.command.AddCostCommand;
import com.dachser.calculator.profit.domain.Cost;
import com.dachser.calculator.profit.infrastructure.mapper.CostMapper;
import com.dachser.calculator.profit.infrastructure.persistence.CostsRepository;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Log4j2
@AllArgsConstructor
@Service
public class CostService {

    private final ShipmentService shipmentService;
    private final CostsRepository costsRepository;
    private final CostMapper costMapper;

    @Transactional
    public Cost create(AddCostCommand command) {
        // Find the shipment or throw a notFoundException
        var shipment = shipmentService.findById(command.shipmentId());

        var cost = new Cost(
            UUID.randomUUID(),
            shipment.getId(),
            command.amount(),
            command.additionalCost(),
            command.description(),
            Instant.now()
        );

        // Mapper to create a Cost entity
        var costEntity = costMapper.toEntity(cost);
        costEntity = costsRepository.save(costEntity);

        return costMapper.toDomain(costEntity);
    }
}
