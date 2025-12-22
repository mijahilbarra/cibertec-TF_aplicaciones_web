package com.cibertec.clase3.infrastructure.dataproviders.implementation;

import com.cibertec.clase3.application.dtos.ResponseDTO;
import com.cibertec.clase3.infrastructure.dataproviders.interfaces.IRickDataProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class RickDataProvider implements IRickDataProvider {
    private final RestTemplate restTemplate;
    private final String url = "https://rickandmortyapi.com/api/character/";

    @Override
    public ResponseDTO getPerson(String id) {
        return restTemplate.getForObject(url + id, ResponseDTO.class);
    }
}
