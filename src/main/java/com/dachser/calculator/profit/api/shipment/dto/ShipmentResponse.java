package com.dachser.calculator.profit.api.shipment.dto;

import java.time.Instant;
import java.util.UUID;

public record ShipmentResponse(UUID id, String description, Instant createdAt) {
}
