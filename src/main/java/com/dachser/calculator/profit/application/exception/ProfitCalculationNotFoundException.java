package com.dachser.calculator.profit.application.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.UUID;

@Getter
@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class ProfitCalculationNotFoundException extends RuntimeException {
    private final UUID shipmentId;
    private final String message;

    public ProfitCalculationNotFoundException(final UUID shipmentId, final String message) {
        this.shipmentId = shipmentId;
        this.message = message;
    }
}
