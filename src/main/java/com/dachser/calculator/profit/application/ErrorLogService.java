package com.dachser.calculator.profit.application;

import com.dachser.calculator.profit.infrastructure.entity.ErrorLog;
import com.dachser.calculator.profit.infrastructure.persistence.ErrorLogRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@Log4j2
@Service
public class ErrorLogService {

    private final ErrorLogRepository errorLogRepository;

    public void save(
        Exception ex,
        HttpServletRequest request
    ) {
        log.error("Saving new ErrorLog: {} - {}", ex.getMessage(), request.getRequestURI());
        ErrorLog log = ErrorLog.builder()
            .id(UUID.randomUUID())
            .exception(ex.getClass().getName())
            .message(ex.getMessage())
            .method(request.getMethod())
            .uri(request.getRequestURI())
            .stackTrace(getStackTrace(ex))
            .createdAt(Instant.now())
            .build();

        errorLogRepository.save(log);
    }

    private String getStackTrace(Exception ex) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);

        ex.printStackTrace(pw);
        return sw.toString();
    }
}
