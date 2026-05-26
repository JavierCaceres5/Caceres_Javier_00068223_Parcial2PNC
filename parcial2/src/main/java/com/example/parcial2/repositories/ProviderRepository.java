package com.example.parcial2.repositories;

import com.example.parcial2.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

import java.util.Optional;

@Repository
public interface ProviderRepository extends JpaRepository<MagicProvider, UUID> {
    Optional<MagicProvider> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCaseAndIdNot(String name, UUID id);
}
