package com.ds.quiz_service.service;

import com.ds.quiz_service.entity.Question;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

//@FeignClient(url = "http://localhost:8082", value = "Question-Client")
@FeignClient(name = "question-service")
public interface QuestionClient {

    @GetMapping("/question/quiz/{quizId}")
    public List<Question> questionsOfQuiz(@PathVariable Long quizId);
}
