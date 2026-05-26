package com.example.parcial2.services;

import com.example.parcial2.common.Type;
import com.example.parcial2.domain.dto.request.CreateArtefactRequest;
import com.example.parcial2.domain.dto.request.UpdateArtefactRequest;
import com.example.parcial2.domain.dto.response.ArtefactResponse;
import com.example.parcial2.domain.dto.response.PageableResponse;
import java.util.UUID;

import java.math.BigDecimal;

public interface ArtefactService {
    ArtefactResponse createArtefact(CreateArtefactRequest request);
    PageableResponse<ArtefactResponse> getAllArtefacts(int page, int size, String sortBy, String sortOrder, Type category, UUID providerId, BigDecimal maxPrice);
    ArtefactResponse getArtefactById(UUID id);
    ArtefactResponse updateArtefact(UUID id, UpdateArtefactRequest request);
    ArtefactResponse deleteArtefact(UUID id);
}
