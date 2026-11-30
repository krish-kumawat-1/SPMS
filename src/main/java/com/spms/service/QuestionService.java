package com.spms.service;

import com.spms.entity.Question;
import com.spms.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository repository;

    public void saveQuestion(
            Question question) {

        repository.save(question);
    }
    public List<Question> getAllQuestions(){

        return repository.findAll();
    }
}