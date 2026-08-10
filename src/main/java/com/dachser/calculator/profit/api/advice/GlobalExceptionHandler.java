package com.dachser.calculator.profit.api.advice;

import com.dachser.calculator.profit.api.advice.error.ErrorResponseDTO;
import com.dachser.calculator.profit.api.advice.error.ErrorResponseDTO.ErrorDetail;
import com.dachser.calculator.profit.application.ErrorLogService;
import com.dachser.calculator.profit.application.exception.ProfitCalculationNotFoundException;
import com.dachser.calculator.profit.application.exception.ShipmentNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import static org.springframework.http.HttpStatus.*;
import static org.springframework.http.ResponseEntity.status;

@RestControllerAdvice
@Log4j2
public class GlobalExceptionHandler {

    private final ErrorLogService errorLogService;

    public GlobalExceptionHandler(ErrorLogService errorLogService) {
        this.errorLogService = errorLogService;
    }

    @ExceptionHandler(ProfitCalculationNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> notFoundProfitCalculation(ProfitCalculationNotFoundException ex, HttpServletRequest request) {
        log.error("Exception: NOT_FOUND/ProfitCalculationNotFoundException id: {}", ex.getShipmentId(), ex);
        errorLogService.save(ex, request);

        return status(NOT_FOUND).body(buildErrorResponseDTO(ex.getMessage(), NOT_FOUND));
    }

    @ExceptionHandler(ShipmentNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> notFoundShipment(ShipmentNotFoundException ex, HttpServletRequest request) {
        log.error("Exception: NOT_FOUND/ShipmentNotFoundException id: {}", ex.getShipmentId(), ex);
        errorLogService.save(ex, request);

        return status(NOT_FOUND).body(buildErrorResponseDTO(ex.getMessage(), NOT_FOUND));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponseDTO> badRequestMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex, HttpServletRequest request) {
        log.error("Exception: BAD_REQUEST/MethodArgumentTypeMismatchException: {}", ex.getMessage(), ex);
        errorLogService.save(ex, request);

        return status(BAD_REQUEST).body(buildErrorResponseDTO(ex.getMessage(), BAD_REQUEST));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneric(Exception ex, HttpServletRequest request) {
        // Generic error handler
        log.error("Exception: BAD_REQUEST/Exception: {}", ex.getMessage(), ex);
        errorLogService.save(ex, request);

        return status(INTERNAL_SERVER_ERROR).body(buildErrorResponseDTO("Internal server error", INTERNAL_SERVER_ERROR));
    }

    private ErrorResponseDTO buildErrorResponseDTO(String message, HttpStatus httpStatus) {
        var errorDetail = new ErrorDetail(httpStatus, message);
        return new ErrorResponseDTO(errorDetail);
    }
}
