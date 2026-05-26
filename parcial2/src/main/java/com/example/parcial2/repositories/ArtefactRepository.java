package com.example.parcial2.repositories;

import com.example.parcial2.common.Type;
import com.example.parcial2.domain.entities.MagicArticle;
import com.example.parcial2.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import java.util.UUID;

import java.util.Optional;

@Repository
public interface ArtefactRepository extends JpaRepository<MagicArticle, UUID>, JpaSpecificationExecutor<MagicArticle> {
    Optional<MagicArticle> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCaseAndIdNot(String name, UUID id);
    boolean existsByProvider(MagicProvider provider);
    long countByType(Type type);
}
