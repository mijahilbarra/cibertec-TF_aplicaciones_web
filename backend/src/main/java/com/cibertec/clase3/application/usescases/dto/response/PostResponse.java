package com.cibertec.clase3.application.usescases.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private int likes;
    private Long authorId;
    private String authorName;
    private Long labelId;
    private String labelName;
    private Instant createdAt;
    private Instant updatedAt;
}
