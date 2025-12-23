package com.cibertec.clase3.application.usescases.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RankingPostResponse {
    private Long postId;
    private String title;
    private int likes;
    private String authorName;
}
