package com.cibertec.clase3.application.usescases.implementation;

import com.cibertec.clase3.application.usescases.dto.response.RankingPostResponse;
import com.cibertec.clase3.application.usescases.dto.response.RankingUserResponse;
import com.cibertec.clase3.application.usescases.interfaces.IDashboardUseCase;
import com.cibertec.clase3.domain.services.interfaces.IPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DashboardUseCase implements IDashboardUseCase {
    private final IPostService postService;

    @Override
    public List<RankingPostResponse> rankingByLikes() {
        return postService.rankingByLikes();
    }

    @Override
    public List<RankingUserResponse> rankingByUser() {
        return postService.rankingByUser();
    }
}
