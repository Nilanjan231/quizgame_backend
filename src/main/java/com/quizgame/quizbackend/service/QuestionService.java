package com.quizgame.quizbackend.service;

import com.quizgame.quizbackend.model.Question;
import com.quizgame.quizbackend.repository.LevelRepository;
import com.quizgame.quizbackend.repository.QuestionRepository;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final LevelRepository levelRepository;

    public QuestionService(QuestionRepository questionRepository, LevelRepository levelRepository) {
        this.questionRepository = questionRepository;
        this.levelRepository = levelRepository;
    }

    public List<Question> getQuestionsByLevel(Long levelId) {
        List<Question> questions = questionRepository.findByLevelId(levelId);
        Collections.shuffle(questions); // Randomize questions
        return questions.size() > 5 ? questions.subList(0, 5) : questions;
    }

    public Question createQuestion(Question question) {
        // Optional: Check if the level exists before saving the question
        levelRepository.findById(question.getLevel().getId())
                .orElseThrow(() -> new RuntimeException("Error: Level not found."));
        return questionRepository.save(question);
    }

    public Question updateQuestion(Long id, Question questionDetails) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Question not found."));

        question.setQuestion(questionDetails.getQuestion());
        question.setOptionA(questionDetails.getOptionA());
        question.setOptionB(questionDetails.getOptionB());
        question.setOptionC(questionDetails.getOptionC());
        question.setOptionD(questionDetails.getOptionD());
        question.setCorrect(questionDetails.getCorrect());
        question.setLevel(questionDetails.getLevel());

        return questionRepository.save(question);
    }

    public void deleteQuestion(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Question not found."));
        questionRepository.delete(question);
    }
}