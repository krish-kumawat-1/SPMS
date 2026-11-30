package com.spms.controller;

import com.spms.entity.Question;
import com.spms.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService service;

    @GetMapping("/add")
    public String addQuestionPage(
            Model model) {

        model.addAttribute(
                "question",
                new Question()
        );

        return "question/add-question";
    }

    @PostMapping("/save")
    public String saveQuestion(
            @ModelAttribute Question question,
            Model model) {

        service.saveQuestion(question);

        model.addAttribute(
                "success",
                "Question Added Successfully"
        );

        model.addAttribute(
                "question",
                new Question()
        );

        return "question/add-question";
    }                                       
    @GetMapping("/list")
    public String questionList(
            Model model){

        model.addAttribute(
                "questions",
                service.getAllQuestions()
        );

        return "question/question-list";
    }
}