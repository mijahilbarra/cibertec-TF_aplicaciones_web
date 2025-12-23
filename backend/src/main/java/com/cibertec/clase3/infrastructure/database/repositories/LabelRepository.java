package com.cibertec.clase3.infrastructure.database.repositories;

import com.cibertec.clase3.infrastructure.database.dto.LabelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LabelRepository extends JpaRepository<LabelEntity, Long> {
    Optional<LabelEntity> findByNameIgnoreCase(String name);

    List<LabelEntity> findAllByOrderByNameAsc();
}
