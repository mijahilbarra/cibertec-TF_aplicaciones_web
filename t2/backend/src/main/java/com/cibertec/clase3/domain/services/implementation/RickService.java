package com.cibertec.clase3.domain.services.implementation;

import com.cibertec.clase3.application.dtos.ResponseDTO;
import com.cibertec.clase3.domain.services.interfaces.IRickService;
import com.cibertec.clase3.infrastructure.dataproviders.interfaces.IRickDataProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RickService implements IRickService {
    private final IRickDataProvider rickDataProvider;

    @Override
    public ResponseDTO getPerson(String id) {
        return rickDataProvider.getPerson(id);
    }
}
