package com.example.parcial2.domain.dto.request;

import com.example.parcial2.common.Type;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateProviderRequest {
    @NotBlank(message = "Provider name cannot be empty.")
    private String name;

    @NotNull(message = "Provider type is required.")
    private Type type;
}
