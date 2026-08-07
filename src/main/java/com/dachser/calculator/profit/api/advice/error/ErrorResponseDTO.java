package com.dachser.calculator.profit.api.advice.error;

import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.time.Instant;

public record ErrorResponseDTO(ErrorDetail errorDetail, ErrorMeta meta) implements Serializable {

    public ErrorResponseDTO(ErrorDetail errorDetail) {
        this(errorDetail, new ErrorMeta());
    }

    public record ErrorDetail(
        String code,
        String title,
        String detail
    ) implements Serializable {

        public ErrorDetail(HttpStatus httpStatus, String message) {
            this(
                String.valueOf(httpStatus.value()),
                httpStatus.getReasonPhrase(),
                message
            );
        }
    }

    record ErrorMeta(
        Instant requestDateTime
    ) implements Serializable {

        public ErrorMeta() {
            this(Instant.now());
        }
    }
}
