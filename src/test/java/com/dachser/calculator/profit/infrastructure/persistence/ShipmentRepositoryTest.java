package com.dachser.calculator.profit.infrastructure.persistence;

import com.dachser.calculator.profit.infrastructure.mocks.ShipmentEntityMock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ShipmentRepositoryTest {

    @Autowired
    private ShipmentRepository shipmentRepository;

    @Test
    void shouldSave() {
        var saved = shipmentRepository.save(
            ShipmentEntityMock.build(UUID.randomUUID())
        );

        assertNotNull(saved.getId());
        assertEquals("Shipment description", saved.getDescription());
        assertNotNull(saved.getCreatedAt());
    }

    @Test
    void shouldFindById() {
        var saved = shipmentRepository.save(
            ShipmentEntityMock.build(UUID.randomUUID())
        );

        var result = shipmentRepository.findById(saved.getId());

        assertTrue(result.isPresent());

        var shipment = result.get();
        assertNotNull(shipment.getId());
        assertEquals("Shipment description", shipment.getDescription());
        assertNotNull(shipment.getCreatedAt());
    }

    @Test
    void shouldReturnEmptyWhenNotExist() {
        var result = shipmentRepository.findById(UUID.randomUUID());

        assertTrue(result.isEmpty());
    }
}
