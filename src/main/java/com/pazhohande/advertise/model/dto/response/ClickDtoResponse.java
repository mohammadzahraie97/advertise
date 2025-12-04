package com.pazhohande.advertise.model.dto.response;

import com.pazhohande.advertise.model.entity.ClickEntity;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ClickDtoResponse {

    private ImpressionDtoResponse impression;
    private Double revenue;

    public ClickDtoResponse(ClickEntity entity) {
        this.impression = new ImpressionDtoResponse(entity.getImpression());
        this.revenue = entity.getRevenue();
    }
}
