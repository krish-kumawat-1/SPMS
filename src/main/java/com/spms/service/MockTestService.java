package com.spms.service;

import com.spms.entity.MockTest;
import com.spms.repository.MockTestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MockTestService {

    @Autowired
    private MockTestRepository repository;

    public void saveTest(
            MockTest test){

        repository.save(test);
    }
}
