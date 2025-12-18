package com.namorada.backend.service;
import org.springframework.stereotype.Service;
import com.namorada.backend.repository.AIPersonalityRepository;
import com.namorada.backend.domain.entity.AIPersonality;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class AIPersonalityService {

    private final AIPersonalityRepository repository;

    public List<AIPersonality> findAll(){
        return repository.findAll();
    }
    public Optional<AIPersonality> findById(Long id){
        return repository.findById(id);
    }

    public AIPersonality save(AIPersonality personality){
        return repository.save(personality);
    }
public void deleteById(long id){
        repository.deleteById(id);
    }
public List<AIPersonality> findByIsPremium(Boolean isPremium){
        return repository.findByIsPremium(isPremium);
    }

}



