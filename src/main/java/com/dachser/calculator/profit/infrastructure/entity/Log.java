package com.dachser.calculator.profit.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "logs")
public class Log {

    @Id
    private UUID id;

    private String level;

    private String operation;

    private String message;

    private Instant created_at;
}
