package com.pazhohande.advertise.controller;

import com.pazhohande.advertise.model.dto.request.ImpressionDtoRequest;
import com.pazhohande.advertise.model.dto.response.ImpressionDtoResponse;
import com.pazhohande.advertise.model.dto.response.MetricDtoResponse;
import com.pazhohande.advertise.model.dto.response.RecommendationDtoResponse;
import com.pazhohande.advertise.service.ImpressionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/impressions")
@Validated
@RequiredArgsConstructor
public class ImpressionController {

    private final ImpressionService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void batchCreate(@Valid @NotEmpty @RequestBody List<ImpressionDtoRequest> requests
            , BindingResult bindingResult) {
        service.batchCreate(requests);
    }

    @GetMapping
    public ResponseEntity<List<ImpressionDtoResponse>> getAll() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @GetMapping("/metrics")
    public ResponseEntity<List<MetricDtoResponse>> getMetricsPerAppIdOrCountryCode(
            @RequestParam(required = false) Integer appId,
            @RequestParam(required = false) String countryCode) {
        return new ResponseEntity<>(service.getMetricsPerAppIdOrCountryCode(appId, countryCode), HttpStatus.OK);
    }

    @GetMapping("/recommendations")
    public ResponseEntity<List<RecommendationDtoResponse>> getRecommendations(
            @RequestParam(required = false) Integer appId,
            @RequestParam(required = false) String countryCode) {
        return new ResponseEntity<>(service.getRecommendations(appId, countryCode), HttpStatus.OK);
    }
}
