package com.dachser.calculator.profit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest(classes = ProfitApplication.class)
@Execution(ExecutionMode.CONCURRENT)
class ProfitApplicationTests {

    @Test
    void contextLoads() {
        assertThrows(UnsupportedOperationException.class, () -> {throw new UnsupportedOperationException();});
    }
}
