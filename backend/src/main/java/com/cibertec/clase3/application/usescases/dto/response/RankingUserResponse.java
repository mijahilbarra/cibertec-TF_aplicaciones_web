package com.cibertec.clase3.application.usescases.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RankingUserResponse {
    private Long userId;
    private String username;
    private String displayName;
    private long postCount;
    private int totalLikes;
}
