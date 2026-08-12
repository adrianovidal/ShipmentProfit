package com.dachser.calculator.profit.infrastructure.persistence;

import com.dachser.calculator.profit.infrastructure.mocks.CostEntityMock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class CostsRepositoryTest {

    @Autowired
    private CostsRepository costsRepository;

    @Test
    void shouldSave() {
        var saved = costsRepository.save(
            CostEntityMock.cost200(UUID.randomUUID())
        );

        assertNotNull(saved.getId());
        assertEquals(new BigDecimal(200), saved.getAmount());
        assertEquals(new BigDecimal(50), saved.getAdditionalCost());
        assertNotNull(saved.getCreatedAt());
    }
}
