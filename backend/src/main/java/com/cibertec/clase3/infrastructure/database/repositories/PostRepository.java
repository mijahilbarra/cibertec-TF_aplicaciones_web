package com.cibertec.clase3.infrastructure.database.repositories;

import com.cibertec.clase3.infrastructure.database.dto.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<PostEntity, Long> {
    List<PostEntity> findByAuthorIdOrderByCreatedAtDesc(Long authorId);

    List<PostEntity> findTop12ByOrderByCreatedAtDesc();

    List<PostEntity> findTop12ByOrderByLikesDesc();

    List<PostEntity> findAllByOrderByCreatedAtDesc();
}
