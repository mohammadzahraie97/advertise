package com.pazhohande.advertise.model.dto.response;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.pazhohande.advertise.model.entity.ImpressionEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class ImpressionDtoResponse {
    private String id;
    @JsonProperty("app_id")
    private Integer appId;
    @JsonProperty("country_code")
    private String countryCode;
    @JsonProperty("advertiser_id")
    private Integer advertiserId;
    private LocalDateTime createDate;

    public ImpressionDtoResponse(ImpressionEntity entity) {
        this.id = entity.getId();
        this.appId = entity.getAppId();
        this.countryCode = entity.getCountryCode();
        this.advertiserId = entity.getAdvertiserId();
        this.createDate = entity.getCreateDate();
    }
}
