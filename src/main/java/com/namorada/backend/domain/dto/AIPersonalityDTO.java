package com.namorada.backend.domain.dto;

import lombok.Data;
@Data
public class AIPersonalityDTO {
    private Long id;
    private String name;
    private String description;
    private String traits; // JSON string for traits like {"romance": 8, "humor": 6}
    private Boolean isPremium;
}