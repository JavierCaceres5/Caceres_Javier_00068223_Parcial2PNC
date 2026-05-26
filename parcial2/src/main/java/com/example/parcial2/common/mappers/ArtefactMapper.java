package com.example.parcial2.common.mappers;

import com.example.parcial2.domain.dto.request.CreateArtefactRequest;
import com.example.parcial2.domain.dto.response.ArtefactResponse;
import com.example.parcial2.domain.entities.MagicArticle;
import com.example.parcial2.domain.entities.MagicProvider;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ArtefactMapper {

    private final ProviderMapper providerMapper;

    public ArtefactMapper(ProviderMapper providerMapper) {
        this.providerMapper = providerMapper;
    }

    public MagicArticle toEntityCreate(CreateArtefactRequest request, MagicProvider provider) {
        return MagicArticle.builder()
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .provider(provider)
                .build();
    }

    public ArtefactResponse toDto(MagicArticle article) {
        return ArtefactResponse.builder()
                .id(article.getId())
                .name(article.getName())
                .type(article.getType())
                .price(article.getPrice())
                .provider(providerMapper.toDto(article.getProvider()))
                .build();
    }

    public List<ArtefactResponse> toPageDto(Page<MagicArticle> page) {
        return page.stream().map(this::toDto).toList();
    }
}
