package com.pazhohande.advertise.model.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pazhohande.advertise.model.entity.ClickEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class ClickDtoRequest {

    @NotBlank
    @JsonProperty("impression_id")
    private String impressionId;

    @NotNull
    private Double revenue;

    public ClickEntity mapToEntity() {
        ClickEntity entity = new ClickEntity();
        entity.setId(UUID.randomUUID().toString());
        entity.setImpressionId(this.impressionId);
        entity.setRevenue(this.revenue);
        return entity;
    }
}
