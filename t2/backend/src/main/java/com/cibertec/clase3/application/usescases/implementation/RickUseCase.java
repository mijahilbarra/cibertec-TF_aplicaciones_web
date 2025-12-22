package com.cibertec.clase3.application.usescases.implementation;

import com.cibertec.clase3.application.dtos.ResponseDTO;
import com.cibertec.clase3.application.usescases.interfaces.IRickUseCase;
import com.cibertec.clase3.domain.services.interfaces.IRickService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RickUseCase implements IRickUseCase {
    private final IRickService rickService;

    @Override
    public ResponseDTO getPerson(String id) {
        return rickService.getPerson(id);
    }
}
