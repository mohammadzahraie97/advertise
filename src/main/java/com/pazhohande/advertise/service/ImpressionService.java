package com.pazhohande.advertise.service;

import com.pazhohande.advertise.model.dto.request.ImpressionDtoRequest;
import com.pazhohande.advertise.model.dto.response.ImpressionDtoResponse;
import com.pazhohande.advertise.model.dto.response.MetricDtoResponse;
import com.pazhohande.advertise.model.dto.response.RecommendationDtoResponse;
import com.pazhohande.advertise.model.entity.ClickEntity;
import com.pazhohande.advertise.model.entity.ImpressionEntity;
import com.pazhohande.advertise.repository.ImpressionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ImpressionService {

    private final ImpressionRepository repository;

    public void batchCreate(List<ImpressionDtoRequest> requests) {
        repository.saveAll(requests.stream()
                .map(ImpressionDtoRequest::mapToEntity)
                .collect(Collectors.toList()));
    }

    public List<ImpressionDtoResponse> getAll() {
        return repository.findAll().stream().map(ImpressionDtoResponse::new).collect(Collectors.toList());
    }

    public List<MetricDtoResponse> getMetricsPerAppIdOrCountryCode(Integer appId, String countryCode) {
        return repository.findAllFetchingClicks(appId, countryCode)
                .parallelStream()
                .collect(Collectors.groupingByConcurrent(
                        e -> e.getAppId() + "|" + e.getCountryCode()))
                .entrySet()
                .parallelStream()
                .map(entry -> {
                    List<ImpressionEntity> impressions = entry.getValue();

                    int totalClicks = 0;
                    double totalRevenue = 0.0;

                    for (ImpressionEntity impression : impressions) {
                        Set<ClickEntity> clicks = impression.getClicks();
                        totalClicks += clicks.size();
                        totalRevenue += clicks.stream()
                                .mapToDouble(ClickEntity::getRevenue)
                                .sum();
                    }

                    MetricDtoResponse response = new MetricDtoResponse(
                            entry.getKey(),
                            impressions.size());
                    response.setClicks(totalClicks);
                    response.setRevenue(totalRevenue);

                    return response;
                })
                .toList();
    }

    public List<RecommendationDtoResponse> getRecommendations(Integer appId, String countryCode){
        Map<String, List<ImpressionEntity>> impressionMap = repository.findAllFetchingClicks(appId, countryCode)
                .parallelStream()
                .collect(Collectors.groupingByConcurrent(
                        e -> e.getAppId() + "|" + e.getCountryCode()));

        return impressionMap.entrySet().parallelStream()
                .map(entry -> {
                    List<ImpressionEntity> impressions = entry.getValue();
                    int impressionCount = impressions.size();

                    double totalRevenue = impressions.stream()
                            .flatMap(imp -> imp.getClicks().stream())
                            .mapToDouble(ClickEntity::getRevenue)
                            .sum();

                    double revenuePerImpression = totalRevenue / impressionCount;

                    List<ImpressionEntity> top5 = impressions.stream()
                            .peek(imp -> imp.setRevenuePerImpressions(revenuePerImpression))
                            .sorted(Comparator.comparingDouble(ImpressionEntity::getRevenuePerImpressions).reversed())
                            .limit(5)
                            .toList();

                    return new RecommendationDtoResponse(entry.getKey(), top5);
                })
                .toList();
    }
}
