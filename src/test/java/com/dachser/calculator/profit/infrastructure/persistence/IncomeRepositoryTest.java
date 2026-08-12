package com.dachser.calculator.profit.infrastructure.persistence;

import com.dachser.calculator.profit.infrastructure.mocks.IncomeEntityMock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
class IncomeRepositoryTest {

    @Autowired
    private IncomeRepository incomeRepository;

    @Test
    void shouldSave() {
        var saved = incomeRepository.save(
            IncomeEntityMock.income1000(UUID.randomUUID())
        );

        assertNotNull(saved.getId());
        assertEquals(new BigDecimal(1000), saved.getAmount());
        assertNotNull(saved.getCreatedAt());
    }
}
