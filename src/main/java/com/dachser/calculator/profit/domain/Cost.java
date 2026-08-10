package com.dachser.calculator.profit.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Cost {

    private UUID id;
    private UUID shipmentId;
    private BigDecimal amount;
    private BigDecimal additionalCost;
    private String description;
    private Instant createdAt;
}
