package com.cibertec.clase3.infrastructure.dataproviders.interfaces;

import com.cibertec.clase3.application.dtos.ResponseDTO;

public interface IRickDataProvider {
    ResponseDTO getPerson(String id);
}
