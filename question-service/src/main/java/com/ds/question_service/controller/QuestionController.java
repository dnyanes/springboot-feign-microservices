package com.ds.question_service.controller;

import com.ds.question_service.entity.Question;
import com.ds.question_service.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    //create

    @PostMapping
    public Question addQuestion(@RequestBody Question question){

        return questionService.add(question);
    }

    @GetMapping
    public List<Question> getAllQuestions(){

        return questionService.get();
    }

    @GetMapping("{id}")
    public Question get(@PathVariable Long id){

        return questionService.get(id);
    }

    @GetMapping("/quiz/{quizId}")
    public List<Question> getQuestionsOfQuiz(@PathVariable Long quizId){

        return questionService.getQuestionsOfQuiz(quizId);
    }
}
