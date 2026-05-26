package com.example.parcial2.services.impl;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import com.example.parcial2.common.Type;
import com.example.parcial2.common.mappers.ArtefactMapper;
import com.example.parcial2.domain.dto.request.CreateArtefactRequest;
import com.example.parcial2.domain.dto.request.UpdateArtefactRequest;
import com.example.parcial2.domain.dto.response.ArtefactResponse;
import com.example.parcial2.domain.dto.response.PageableResponse;
import com.example.parcial2.domain.entities.MagicArticle;
import com.example.parcial2.domain.entities.MagicProvider;
import com.example.parcial2.exceptions.BusinessRuleException;
import com.example.parcial2.exceptions.ConflictException;
import com.example.parcial2.exceptions.ResourceNotFoundException;
import com.example.parcial2.repositories.ArtefactRepository;
import com.example.parcial2.repositories.ProviderRepository;
import com.example.parcial2.services.ArtefactService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ArtefactServiceImpl implements ArtefactService {
    private final ArtefactRepository artefactRepository;
    private final ProviderRepository providerRepository;
    private final ArtefactMapper artefactMapper;

    @Override
    @Transactional
    public ArtefactResponse createArtefact(CreateArtefactRequest request) {
        artefactRepository.findByNameIgnoreCase(request.getName()).ifPresent(a -> {
            throw new ConflictException("An article with the name '" + request.getName() + "' already exists.");
        });

        MagicProvider provider = providerRepository.findById(request.getProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Provider with id " + request.getProviderId() + " not found."));

        if (!provider.getType().equals(request.getType()))
            throw new BusinessRuleException("Article type " + request.getType() + " does not match provider type " + provider.getType() + ".");

        return artefactMapper.toDto(artefactRepository.save(artefactMapper.toEntityCreate(request, provider)));
    }

    @Override
    public PageableResponse<ArtefactResponse> getAllArtefacts(int page, int size, String sortBy, String sortOrder, Type category, UUID providerId, BigDecimal maxPrice) {
        Sort sort = sortOrder.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<MagicArticle> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (category != null) predicates.add(cb.equal(root.get("type"), category));
            if (providerId != null) predicates.add(cb.equal(root.get("provider").get("id"), providerId));
            if (maxPrice != null) predicates.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<MagicArticle> artefactPage = artefactRepository.findAll(spec, pageable);

        if (artefactPage.getTotalElements() == 0)
            throw new ResourceNotFoundException("No articles found with the given filters.");

        return PageableResponse.<ArtefactResponse>builder()
                .content(artefactMapper.toPageDto(artefactPage))
                .page(artefactPage.getNumber())
                .size(artefactPage.getSize())
                .totalElements(artefactPage.getTotalElements())
                .totalPages(artefactPage.getTotalPages())
                .last(artefactPage.isLast())
                .build();
    }

    @Override
    public ArtefactResponse getArtefactById(UUID id) {
        return artefactMapper.toDto(artefactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article with id " + id + " not found."))
        );
    }

    @Override
    @Transactional
    public ArtefactResponse updateArtefact(UUID id, UpdateArtefactRequest request) {
        MagicArticle existing = artefactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article with id " + id + " not found."));

        if (request.getName() != null && !request.getName().equalsIgnoreCase(existing.getName())) {
            if (artefactRepository.existsByNameIgnoreCaseAndIdNot(request.getName(), id))
                throw new ConflictException("An article with the name '" + request.getName() + "' already exists.");
            existing.setName(request.getName());
        }

        MagicProvider provider = existing.getProvider();
        if (request.getProviderId() != null) {
            provider = providerRepository.findById(request.getProviderId())
                    .orElseThrow(() -> new ResourceNotFoundException("Provider with id " + request.getProviderId() + " not found."));
            existing.setProvider(provider);
        }

        Type finalType = request.getType() != null ? request.getType() : existing.getType();
        if (!provider.getType().equals(finalType))
            throw new BusinessRuleException("Article type " + finalType + " does not match provider type " + provider.getType() + ".");

        if (request.getType() != null) existing.setType(request.getType());
        if (request.getPrice() != null) {
            if (request.getPrice().signum() <= 0)
                throw new BusinessRuleException("Price must be greater than 0.");
            existing.setPrice(request.getPrice());
        }

        return artefactMapper.toDto(artefactRepository.save(existing));
    }

    @Override
    @Transactional
    public ArtefactResponse deleteArtefact(UUID id) {
        MagicArticle existing = artefactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article with id " + id + " not found."));
        artefactRepository.deleteById(id);
        return artefactMapper.toDto(existing);
    }
}
