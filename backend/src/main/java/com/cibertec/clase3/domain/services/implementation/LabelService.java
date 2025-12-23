package com.cibertec.clase3.domain.services.implementation;

import com.cibertec.clase3.application.usescases.dto.response.LabelResponse;
import com.cibertec.clase3.domain.services.interfaces.ILabelService;
import com.cibertec.clase3.infrastructure.database.dto.LabelEntity;
import com.cibertec.clase3.infrastructure.database.repositories.LabelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LabelService implements ILabelService {
    private final LabelRepository labelRepository;

    @Override
    @Transactional(readOnly = true)
    public List<LabelResponse> listLabels() {
        return labelRepository.findAllByOrderByNameAsc()
                .stream()
                .map(label -> LabelResponse.builder()
                        .id(label.getId())
                        .name(label.getName())
                        .build())
                .toList();
    }

    @Override
    public LabelEntity resolveLabel(Long labelId, String labelName) {
        if (labelId != null) {
            return labelRepository.findById(labelId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Label not found"));
        }
        String normalized = normalizeLabelName(labelName);
        if (normalized == null) {
            return null;
        }
        return labelRepository.findByNameIgnoreCase(normalized)
                .orElseGet(() -> {
                    LabelEntity label = new LabelEntity();
                    label.setName(normalized);
                    return labelRepository.save(label);
                });
    }

    private String normalizeLabelName(String labelName) {
        if (labelName == null) {
            return null;
        }
        String trimmed = labelName.trim();
        if (trimmed.isEmpty()) {
            return null;
        }
        return trimmed;
    }
}
