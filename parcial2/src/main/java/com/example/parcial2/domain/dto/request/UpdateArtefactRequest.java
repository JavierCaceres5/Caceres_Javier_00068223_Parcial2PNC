package com.example.parcial2.domain.dto.request;

import com.example.parcial2.common.Type;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateArtefactRequest {
    private String name;
    private Type type;
    private BigDecimal price;
    private Long providerId;
}
