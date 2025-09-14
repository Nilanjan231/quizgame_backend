package com.quizgame.quizbackend.repository;

import com.quizgame.quizbackend.model.Level;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LevelRepository extends JpaRepository<Level, Long> {
}
