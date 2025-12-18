package com.namorada.backend.repository;

import com.namorada.backend.neo4j.entity.Emotion;
import org.springframework.data.neo4j.repository.Neo4jRepository;

public interface EmotionRepository extends Neo4jRepository<Emotion, Long> {
}