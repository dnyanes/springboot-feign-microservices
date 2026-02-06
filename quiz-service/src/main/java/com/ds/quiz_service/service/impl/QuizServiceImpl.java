package com.ds.quiz_service.service.impl;

import com.ds.quiz_service.entity.Quiz;
import com.ds.quiz_service.repository.QuizRepository;
import com.ds.quiz_service.service.QuestionClient;
import com.ds.quiz_service.service.QuizService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServiceImpl implements QuizService {

    private QuizRepository quizRepository;

    private QuestionClient questionClient;

    public QuizServiceImpl(QuizRepository quizRepository, QuestionClient questionClient) {
        this.quizRepository = quizRepository;
        this.questionClient = questionClient;
    }

    @Override
    public List<Quiz> getAll() {

        return quizRepository.findAll().stream().map(quiz -> {
            quiz.setQuestions(questionClient.questionsOfQuiz(quiz.getId()));
            return quiz;
        }).toList();
    }

    @Override
    public Quiz create(Quiz quiz) {
        return quizRepository.save(quiz);
    }

    @Override
    public Quiz get(Long id) {
        Quiz quiz = quizRepository.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
        quiz.setQuestions(questionClient.questionsOfQuiz(quiz.getId()));
        return quiz;
    }
}
