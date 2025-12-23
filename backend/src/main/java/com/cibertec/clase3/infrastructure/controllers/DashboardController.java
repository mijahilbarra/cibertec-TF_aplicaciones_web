package com.cibertec.clase3.infrastructure.controllers;

import com.cibertec.clase3.application.usescases.dto.response.RankingPostResponse;
import com.cibertec.clase3.application.usescases.dto.response.RankingUserResponse;
import com.cibertec.clase3.application.usescases.interfaces.IDashboardUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final IDashboardUseCase dashboardUseCase;

    @GetMapping("/ranking/likes")
    public ResponseEntity<List<RankingPostResponse>> rankingByLikes() {
        return ResponseEntity.ok(dashboardUseCase.rankingByLikes());
    }

    @GetMapping("/ranking/users")
    public ResponseEntity<List<RankingUserResponse>> rankingByUser() {
        return ResponseEntity.ok(dashboardUseCase.rankingByUser());
    }
}
