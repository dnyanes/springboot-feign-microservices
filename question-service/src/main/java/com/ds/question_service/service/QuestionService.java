package com.ds.question_service.service;

import com.ds.question_service.entity.Question;

import java.util.List;

public interface QuestionService {

    public List<Question> get();

    public Question get(Long id);

    public Question add(Question question);

    public List<Question> getQuestionsOfQuiz(Long quizId);
}
