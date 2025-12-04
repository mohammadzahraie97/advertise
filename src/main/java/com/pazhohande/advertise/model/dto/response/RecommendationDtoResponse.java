package com.pazhohande.advertise.model.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pazhohande.advertise.model.entity.ImpressionEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationDtoResponse {

    @JsonProperty("app_id")
    private Integer appId;
    @JsonProperty("country_code")
    private String countryCode;
    @JsonProperty("recommended_advertiser_ids")
    private List<Integer> recommendedAdvertiserIds;

    public RecommendationDtoResponse(String key, List<ImpressionEntity> top5) {
        String[] parts = key.split("\\|");
        this.appId = Integer.valueOf(parts[0]);
        if (parts.length == 2) {
            this.countryCode = parts[1];
        }
        this.recommendedAdvertiserIds = top5.stream()
                .map(ImpressionEntity::getAdvertiserId)
                .distinct()
                .collect(Collectors.toList());
    }
}
