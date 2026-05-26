package com.example.parcial2.services.impl;

import lombok.RequiredArgsConstructor;
import com.example.parcial2.common.mappers.ProviderMapper;
import com.example.parcial2.domain.dto.request.CreateProviderRequest;
import com.example.parcial2.domain.dto.request.UpdateProviderRequest;
import com.example.parcial2.domain.dto.response.ProviderResponse;
import com.example.parcial2.domain.entities.MagicProvider;
import com.example.parcial2.exceptions.ConflictException;
import com.example.parcial2.exceptions.ResourceNotFoundException;
import com.example.parcial2.repositories.ArtefactRepository;
import com.example.parcial2.repositories.ProviderRepository;
import com.example.parcial2.services.ProviderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {
    private final ProviderRepository providerRepository;
    private final ArtefactRepository artefactRepository;
    private final ProviderMapper providerMapper;

    @Override
    @Transactional
    public ProviderResponse createProvider(CreateProviderRequest request) {
        providerRepository.findByNameIgnoreCase(request.getName()).ifPresent(p -> {
            throw new ConflictException("A provider with that name already exists.");
        });
        return providerMapper.toDto(providerRepository.save(providerMapper.toEntityCreate(request)));
    }

    @Override
    public ProviderResponse getProviderById(UUID id) {
        return providerMapper.toDto(providerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Provider with id " + id + " not found."))
        );
    }

    @Override
    @Transactional
    public ProviderResponse updateProvider(UUID id, UpdateProviderRequest request) {
        MagicProvider existing = providerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Provider with id " + id + " not found."));

        if (request.getName() != null && !request.getName().equalsIgnoreCase(existing.getName())) {
            if (providerRepository.existsByNameIgnoreCaseAndIdNot(request.getName(), id))
                throw new ConflictException("A provider with the name '" + request.getName() + "' already exists.");
            existing.setName(request.getName());
        }
        if (request.getType() != null) existing.setType(request.getType());

        return providerMapper.toDto(providerRepository.save(existing));
    }

    @Override
    @Transactional
    public ProviderResponse deleteProvider(UUID id) {
        MagicProvider existing = providerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Provider with id " + id + " not found."));

        if (artefactRepository.existsByProvider(existing))
            throw new ConflictException("Cannot delete provider with associated articles. Remove or reassign articles first.");

        providerRepository.deleteById(id);
        return providerMapper.toDto(existing);
    }
}
