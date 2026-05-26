package com.example.parcial2.domain.dto.request;

import com.example.parcial2.common.Type;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateArtefactRequest {
    @NotBlank(message = "Article name cannot be empty.")
    private String name;

    @NotNull(message = "Article type is required.")
    private Type type;

    @NotNull(message = "Price is required.")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0.")
    private BigDecimal price;

    @NotNull(message = "Provider ID is required.")
    private UUID providerId;
}
