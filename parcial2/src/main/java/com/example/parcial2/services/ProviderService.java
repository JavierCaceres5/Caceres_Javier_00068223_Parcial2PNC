package com.example.parcial2.services;

import com.example.parcial2.domain.dto.request.CreateProviderRequest;
import com.example.parcial2.domain.dto.request.UpdateProviderRequest;
import com.example.parcial2.domain.dto.response.ProviderResponse;
import java.util.UUID;
public interface ProviderService {
    ProviderResponse createProvider(CreateProviderRequest request);
    ProviderResponse getProviderById(UUID id);
    ProviderResponse updateProvider(UUID id, UpdateProviderRequest request);
    ProviderResponse deleteProvider(UUID id);
}
