package com.namorada.backend.mapper;

import com.namorada.backend.domain.entity.AIPersonality;
import com.namorada.backend.domain.dto.AIPersonalityDTO;

public class AIPersonalityMapper {

    public AIPersonalityDTO toDTO(AIPersonality entity) {
        AIPersonalityDTO dto = new AIPersonalityDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        dto.setTraits(entity.getTraits());
        dto.setIsPremium(entity.getIsPremium());
        return dto;
    }

    public AIPersonality toEntity(AIPersonalityDTO dto) {
        AIPersonality entity = new AIPersonality();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setTraits(dto.getTraits());
        entity.setIsPremium(dto.getIsPremium());
        return entity;
    }
}