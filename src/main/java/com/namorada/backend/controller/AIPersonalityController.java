package com.namorada.backend.controller;

import com.namorada.backend.domain.dto.AIPersonalityDTO;
import com.namorada.backend.mapper.AIPersonalityMapper;
import com.namorada.backend.service.AIPersonalityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personalities")
@RequiredArgsConstructor
public class AIPersonalityController {

    private final AIPersonalityService service;
    private final AIPersonalityMapper mapper;

    @GetMapping
    public ResponseEntity<List<AIPersonalityDTO>> getAll() {
        List<AIPersonalityDTO> dtos = service.findAll().stream()
            .map(mapper::toDTO)
            .toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AIPersonalityDTO> getById(@PathVariable Long id) {
        return service.findById(id)
            .map(mapper::toDTO)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AIPersonalityDTO> create(@RequestBody AIPersonalityDTO dto) {
        var entity = mapper.toEntity(dto);
        var saved = service.save(entity);
        var response = mapper.toDTO(saved);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}