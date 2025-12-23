package com.cibertec.clase3.application.usescases.interfaces;

import com.cibertec.clase3.application.usescases.dto.response.RankingPostResponse;
import com.cibertec.clase3.application.usescases.dto.response.RankingUserResponse;

import java.util.List;

public interface IDashboardUseCase {
    List<RankingPostResponse> rankingByLikes();

    List<RankingUserResponse> rankingByUser();
}
