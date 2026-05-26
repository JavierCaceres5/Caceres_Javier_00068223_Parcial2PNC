package com.example.parcial2.domain.dto.response;

import com.example.parcial2.common.Type;
import lombok.*;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProviderResponse {
    private UUID id;
    private String name;
    private Type type;
    private Boolean active;
}
