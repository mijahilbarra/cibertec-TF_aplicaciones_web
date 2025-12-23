package com.cibertec.clase3.application.usescases.implementation;

import com.cibertec.clase3.application.usescases.dto.response.LabelResponse;
import com.cibertec.clase3.application.usescases.interfaces.ILabelUseCase;
import com.cibertec.clase3.domain.services.interfaces.ILabelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class LabelUseCase implements ILabelUseCase {
    private final ILabelService labelService;

    @Override
    public List<LabelResponse> listLabels() {
        return labelService.listLabels();
    }
}
