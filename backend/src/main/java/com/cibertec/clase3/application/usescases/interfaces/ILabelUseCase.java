package com.cibertec.clase3.application.usescases.interfaces;

import com.cibertec.clase3.application.usescases.dto.response.LabelResponse;

import java.util.List;

public interface ILabelUseCase {
    List<LabelResponse> listLabels();
}
