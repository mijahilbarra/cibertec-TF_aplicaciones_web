package com.cibertec.clase3.infrastructure.controllers;

import com.cibertec.clase3.application.usescases.dto.response.LabelResponse;
import com.cibertec.clase3.application.usescases.interfaces.ILabelUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/labels")
@RequiredArgsConstructor
public class LabelController {
    private final ILabelUseCase labelUseCase;

    @GetMapping
    public ResponseEntity<List<LabelResponse>> list() {
        return ResponseEntity.ok(labelUseCase.listLabels());
    }
}
