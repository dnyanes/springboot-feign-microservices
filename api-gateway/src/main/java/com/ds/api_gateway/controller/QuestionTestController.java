package com.ds.api_gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/question-test")
public class QuestionTestController {

    @GetMapping
    public String testQuestion(){
        return "This is question test controller";
    }
}
