package com.namorada.backend.neo4j.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.GeneratedValue;

@Node
@Data
@NoArgsConstructor
public class Emotion {

    @Id
    @GeneratedValue
    private Long id;

    private String humor; // ex: "feliz", "triste"

    private int intensity; // 1-10
}