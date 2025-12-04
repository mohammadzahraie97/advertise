package com.pazhohande.advertise.service;

import com.pazhohande.advertise.model.dto.request.ClickDtoRequest;
import com.pazhohande.advertise.model.dto.response.ClickDtoResponse;
import com.pazhohande.advertise.repository.ClickRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClickService {

    private final ClickRepository repository;

    public void batchCreate(List<ClickDtoRequest> requests) {
        repository.saveAll(requests.stream()
                .map(ClickDtoRequest::mapToEntity)
                .collect(Collectors.toList()));
    }


    public List<ClickDtoResponse> getAll() {
        return repository.findAllWithImpression()
                .stream()
                .map(ClickDtoResponse::new)
                .collect(Collectors.toList());
    }
}
