package com.namorada.backend.service;
import com.namorada.backend.neo4j.entity.Emotion;
import com.namorada.backend.repository.EmotionRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmotionService {
    private final EmotionRepository repository;

    public List<Emotion> findAll(){
        return repository.findAll();
    }


    public Emotion save(Emotion emotion){
        return repository.save(null);
    }







}
