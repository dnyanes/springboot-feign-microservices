package com.ds.quiz_service.service;

import com.ds.quiz_service.entity.Question;
import com.ds.quiz_service.entity.Quiz;

import java.util.List;

public interface QuizService {

    public List<Quiz> getAll();

    public Quiz create(Quiz quiz);

    public Quiz get(Long id);
}
