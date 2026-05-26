package com.example.parcial2.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.example.parcial2.domain.dto.request.CreateProviderRequest;
import com.example.parcial2.domain.dto.request.UpdateProviderRequest;
import com.example.parcial2.domain.dto.response.GeneralResponse;
import com.example.parcial2.services.ProviderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/providers")
@RequiredArgsConstructor
public class ProviderController {
    private final ProviderService providerService;

    @PostMapping
    public ResponseEntity<GeneralResponse> createProvider(@RequestBody @Valid CreateProviderRequest request) {
        return buildResponse("Provider created successfully", HttpStatus.CREATED, providerService.createProvider(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getProviderById(@PathVariable UUID id) {
        return buildResponse("Provider found", HttpStatus.OK, providerService.getProviderById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> updateProvider(@PathVariable UUID id, @RequestBody UpdateProviderRequest request) {
        return buildResponse("Provider updated successfully", HttpStatus.OK, providerService.updateProvider(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse> deleteProvider(@PathVariable UUID id) {
        return buildResponse("Provider deleted successfully", HttpStatus.OK, providerService.deleteProvider(id));
    }

    private ResponseEntity<GeneralResponse> buildResponse(String message, HttpStatus status, Object data) {
        return ResponseEntity.status(status)
                .body(GeneralResponse.builder()
                        .message(message)
                        .status(status.value())
                        .time(LocalDateTime.now())
                        .data(data)
                        .build()
                );
    }
}
