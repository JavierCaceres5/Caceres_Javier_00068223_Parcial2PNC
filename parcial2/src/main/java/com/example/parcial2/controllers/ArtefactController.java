package com.example.parcial2.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.example.parcial2.common.Type;
import com.example.parcial2.domain.dto.request.CreateArtefactRequest;
import com.example.parcial2.domain.dto.request.UpdateArtefactRequest;
import com.example.parcial2.domain.dto.response.GeneralResponse;
import com.example.parcial2.services.ArtefactService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/artefacts")
@RequiredArgsConstructor
public class ArtefactController {
    private final ArtefactService artefactService;

    @PostMapping
    public ResponseEntity<GeneralResponse> createArtefact(@RequestBody @Valid CreateArtefactRequest request) {
        return buildResponse("Article created successfully", HttpStatus.CREATED, artefactService.createArtefact(request));
    }

    @GetMapping
    public ResponseEntity<GeneralResponse> getAllArtefacts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortOrder,
            @RequestParam(required = false) Type category,
            @RequestParam(required = false) UUID provider,
            @RequestParam(required = false) BigDecimal maxPrice
    ) {
        return buildResponse("Articles found", HttpStatus.OK, artefactService.getAllArtefacts(page, size, sortBy, sortOrder, category, provider, maxPrice));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getArtefactById(@PathVariable UUID id) {
        return buildResponse("Article found", HttpStatus.OK, artefactService.getArtefactById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> updateArtefact(@PathVariable UUID id, @RequestBody UpdateArtefactRequest request) {
        return buildResponse("Article updated successfully", HttpStatus.OK, artefactService.updateArtefact(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse> deleteArtefact(@PathVariable UUID id) {
        return buildResponse("Article deleted successfully", HttpStatus.OK, artefactService.deleteArtefact(id));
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
