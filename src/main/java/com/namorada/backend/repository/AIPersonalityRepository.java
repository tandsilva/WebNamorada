package com.namorada.backend.repository;
import com.namorada.backend.domain.entity.AIPersonality;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AIPersonalityRepository extends JpaRepository<AIPersonality, Long> {
    List<AIPersonality> findByIsPremium(Boolean isPremium);
}