package com.pazhohande.advertise.controller;

import com.pazhohande.advertise.model.dto.request.ClickDtoRequest;
import com.pazhohande.advertise.model.dto.request.ImpressionDtoRequest;
import com.pazhohande.advertise.model.dto.response.ClickDtoResponse;
import com.pazhohande.advertise.model.entity.ClickEntity;
import com.pazhohande.advertise.model.entity.ImpressionEntity;
import com.pazhohande.advertise.service.ClickService;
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
@RequestMapping("/clicks")
@Validated
@RequiredArgsConstructor
public class ClickController {

    private final ClickService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void batchCreate(@Valid @NotEmpty @RequestBody List<ClickDtoRequest> requests
            , BindingResult bindingResult){
        service.batchCreate(requests);
    }

    @GetMapping
    public ResponseEntity<List<ClickDtoResponse>> getAll(){
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }
}
