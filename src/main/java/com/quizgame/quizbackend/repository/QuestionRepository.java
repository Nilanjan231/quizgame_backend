package com.quizgame.quizbackend.repository;

import com.quizgame.quizbackend.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByLevelId(Long levelId);
}
