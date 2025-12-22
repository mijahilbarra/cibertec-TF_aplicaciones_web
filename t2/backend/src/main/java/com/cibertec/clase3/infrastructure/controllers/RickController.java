package com.cibertec.clase3.infrastructure.controllers;

import com.cibertec.clase3.application.dtos.ResponseDTO;
import com.cibertec.clase3.application.usescases.interfaces.IRickUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/person")
@RequiredArgsConstructor
public class RickController {
    private final IRickUseCase rickUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO> getPerson(@PathVariable String id) {
        return ResponseEntity.ok(rickUseCase.getPerson(id));
    }
}
