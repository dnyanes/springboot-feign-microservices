package com.ds.quiz_service.controller;

import com.ds.quiz_service.entity.Quiz;
import com.ds.quiz_service.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // create

    @PostMapping
    public Quiz addQuiz(@RequestBody Quiz quiz){
        return quizService.create(quiz);
    }

    @GetMapping
    public List<Quiz> getAll(){
        return quizService.getAll();
    }

    @GetMapping("/{id}")
    public Quiz getById(@PathVariable Long id){
        return quizService.get(id);
    }
}
