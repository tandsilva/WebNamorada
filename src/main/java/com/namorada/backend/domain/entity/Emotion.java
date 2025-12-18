package com.namorada.backend.domain.entity;

import org.springframework.data.neo4j.core.schema.Node;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Node
public class Emotion {
@Id 
@GeneratedValue
private Long id;
private String humor; // ex: "alegre", "deprimido"
private int intensity;
}
