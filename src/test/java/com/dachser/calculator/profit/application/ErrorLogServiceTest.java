package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import com.dachser.calculator.profit.infrastructure.entity.ErrorLog;
import com.dachser.calculator.profit.infrastructure.persistence.ErrorLogRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletRequest;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
@Execution(ExecutionMode.CONCURRENT)
class ErrorLogServiceTest {

    @Mock
    ErrorLogRepository errorLogRepository;

    @InjectMocks
    ErrorLogService errorLogService;

    @Test
    void shouldSaveNewLogException() {
        var shipmentId = UUID.randomUUID();
        var exception = new ShipmentNotFoundException(shipmentId, "ErrorHandler");

        var request = new MockHttpServletRequest();
        request.setMethod("GET");
        request.setRequestURI("/shipment/" + shipmentId + "/profit");

        errorLogService.save(exception, request);

        var captor = ArgumentCaptor.forClass(ErrorLog.class);
        verify(errorLogRepository).save(captor.capture());

        var errorLog = captor.getValue();
        assertThat(errorLog)
            .hasNoNullFieldsOrProperties()
            .hasFieldOrPropertyWithValue("exception", "com.dachser.calculator.profit.application.exception.ShipmentNotFoundException")
            .hasFieldOrPropertyWithValue("method", "GET")
            .hasFieldOrPropertyWithValue("message", "ErrorHandler")
            .hasFieldOrPropertyWithValue("uri", "/shipment/" + shipmentId + "/profit");
        assertThat(errorLog.getId())
            .isNotNull();
        assertThat(errorLog.getStackTrace())
            .isNotNull();
        assertThat(errorLog.getCreatedAt())
            .isNotNull();
    }
}
