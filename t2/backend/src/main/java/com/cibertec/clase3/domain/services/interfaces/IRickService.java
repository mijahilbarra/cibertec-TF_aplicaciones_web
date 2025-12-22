package com.cibertec.clase3.domain.services.interfaces;

import com.cibertec.clase3.application.dtos.ResponseDTO;

public interface IRickService {
    ResponseDTO getPerson(String id);
}
