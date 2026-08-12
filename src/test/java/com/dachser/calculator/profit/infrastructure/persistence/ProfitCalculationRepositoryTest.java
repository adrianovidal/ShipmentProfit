package com.dachser.calculator.profit.infrastructure.persistence;

import com.dachser.calculator.profit.infrastructure.mocks.ProfitCalculationEntityMock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProfitCalculationRepositoryTest {

    @Autowired
    private ProfitCalculationRepository profitCalculationRepository;

    @Test
    void shouldSave() {
        var saved = profitCalculationRepository.save(
            ProfitCalculationEntityMock.build()
        );

        assertNotNull(saved.getId());
        assertEquals(new BigDecimal(1000), saved.getTotalIncome());
        assertEquals(new BigDecimal(200), saved.getTotalCost());
        assertEquals(new BigDecimal(800), saved.getProfit());
        assertNotNull(saved.getCalculatedAt());
    }

    @Test
    void shouldFindById() {
        var saved = profitCalculationRepository.save(
            ProfitCalculationEntityMock.build(UUID.randomUUID())
        );

        var result = profitCalculationRepository.findById(saved.getId());

        assertTrue(result.isPresent());

        var entity = result.get();
        assertNotNull(entity.getId());
        assertEquals(new BigDecimal(1000), entity.getTotalIncome());
        assertEquals(new BigDecimal(200), entity.getTotalCost());
        assertEquals(new BigDecimal(800), entity.getProfit());
        assertNotNull(entity.getCalculatedAt());
    }

    @Test
    void shouldReturnEmptyWhenNotExist() {
        var result = profitCalculationRepository.findById(UUID.randomUUID());

        assertTrue(result.isEmpty());
    }
}
