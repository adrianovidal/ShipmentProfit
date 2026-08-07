package com.dachser.calculator.profit.api.advice;

import com.dachser.calculator.profit.api.advice.error.ErrorResponseDTO;
import com.dachser.calculator.profit.api.advice.error.ErrorResponseDTO.ErrorDetail;
import com.dachser.calculator.profit.application.exception.ProfitCalculationNotFoundException;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.ResponseEntity.status;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProfitCalculationNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> notFoundProfitCalculation(ProfitCalculationNotFoundException ex) {
        return status(NOT_FOUND).body(buildErrorResponseDTO(ex, NOT_FOUND));
    }

    @ExceptionHandler(ShipmentNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> notFoundShipment(ShipmentNotFoundException ex) {
        return status(NOT_FOUND).body(buildErrorResponseDTO(ex, NOT_FOUND));
    }

    private ErrorResponseDTO buildErrorResponseDTO(Exception ex, HttpStatus httpStatus) {
        var errorDetail = new ErrorDetail(httpStatus, ex.getMessage());
        return new ErrorResponseDTO(errorDetail);
    }
}
