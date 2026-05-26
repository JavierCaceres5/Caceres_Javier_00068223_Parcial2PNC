package com.example.parcial2.domain.dto.response;

import com.example.parcial2.common.Type;
import lombok.*;
import java.util.UUID;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArtefactResponse {
    private UUID id;
    private String name;
    private Type type;
    private BigDecimal price;
    private ProviderResponse provider;
}
