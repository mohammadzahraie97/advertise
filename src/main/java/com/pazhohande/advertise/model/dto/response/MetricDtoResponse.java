package com.pazhohande.advertise.model.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class MetricDtoResponse {

    @JsonProperty("app_id")
    private Integer appId;
    @JsonProperty("country_code")
    private String countryCode;
    private Integer impressions;
    private Integer clicks;
    private Double revenue;

    public MetricDtoResponse(String mapKey, Integer impressions) {
        String[] parts = mapKey.split("\\|");
        this.appId = Integer.valueOf(parts[0]);
        if (parts.length == 2) {
            this.countryCode = parts[1];
        }
        this.impressions = impressions;
    }
}
