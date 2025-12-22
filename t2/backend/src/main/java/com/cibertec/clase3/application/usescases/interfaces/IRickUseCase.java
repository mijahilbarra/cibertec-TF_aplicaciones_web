package com.cibertec.clase3.application.usescases.interfaces;

import com.cibertec.clase3.application.dtos.ResponseDTO;

public interface IRickUseCase {
    ResponseDTO getPerson(String id);
}
