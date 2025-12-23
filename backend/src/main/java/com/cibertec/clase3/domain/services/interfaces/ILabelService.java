package com.cibertec.clase3.domain.services.interfaces;

import com.cibertec.clase3.application.usescases.dto.response.LabelResponse;
import com.cibertec.clase3.infrastructure.database.dto.LabelEntity;

import java.util.List;

public interface ILabelService {
    List<LabelResponse> listLabels();

    LabelEntity resolveLabel(Long labelId, String labelName);
}
