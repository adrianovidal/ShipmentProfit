package com.dachser.calculator.profit.api.shipment.dto;

import com.fasterxml.jackson.annotation.JsonSetter;
import jakarta.annotation.Nonnull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class RequestDTO {
    @Nonnull
    private Double income;
    private Double cost;
    private Double additionalCost;

    @JsonSetter
    public void setCost(Double cost) {
        this.cost = cost == null ? 0 : cost;
    }

    @JsonSetter
    public void setAdditionalCost(Double additionalCost) {
        this.additionalCost = additionalCost == null ? 0 : additionalCost;
    }
}
