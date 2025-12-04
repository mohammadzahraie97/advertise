package com.pazhohande.advertise.model.dto.request;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.pazhohande.advertise.model.entity.ImpressionEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.StringUtils;

import java.util.UUID;

@Setter
@Getter
public class ImpressionDtoRequest {
    @NotBlank
    private String id;

    @NotNull
    @JsonProperty("app_id")
    private Integer appId;

    @JsonProperty("country_code")
    private String countryCode;

    @NotNull
    @JsonProperty("advertiser_id")
    private Integer advertiserId;

    public ImpressionEntity mapToEntity(){
        ImpressionEntity entity = new ImpressionEntity();
        if (StringUtils.hasText(this.id)){
            entity.setId(this.id);
        }else {
            entity.setId(UUID.randomUUID().toString());
        }
        entity.setAppId(this.appId);
        entity.setCountryCode(this.countryCode);
        entity.setAdvertiserId(this.advertiserId);
        return entity;
    }
}
