package com.example.parcial2.common.mappers;

import com.example.parcial2.domain.dto.request.CreateProviderRequest;
import com.example.parcial2.domain.dto.response.ProviderResponse;
import com.example.parcial2.domain.entities.MagicProvider;
import org.springframework.stereotype.Component;

@Component
public class ProviderMapper {

    public MagicProvider toEntityCreate(CreateProviderRequest request) {
        return MagicProvider.builder()
                .name(request.getName())
                .type(request.getType())
                .active(true)
                .build();
    }

    public ProviderResponse toDto(MagicProvider provider) {
        return ProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .type(provider.getType())
                .active(provider.getActive())
                .build();
    }
}
