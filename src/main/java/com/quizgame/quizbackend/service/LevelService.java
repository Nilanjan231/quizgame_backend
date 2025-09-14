package com.quizgame.quizbackend.service;

import com.quizgame.quizbackend.model.Level;
import com.quizgame.quizbackend.repository.LevelRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LevelService {

    private final LevelRepository levelRepository;

    public LevelService(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    public List<Level> getAllLevels() {
        return levelRepository.findAll();
    }
}
