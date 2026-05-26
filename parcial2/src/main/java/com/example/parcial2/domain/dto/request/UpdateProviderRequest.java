package com.example.parcial2.domain.dto.request;

import com.example.parcial2.common.Type;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProviderRequest {
    private String name;
    private Type type;
}
