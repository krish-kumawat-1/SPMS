package com.spms.controller;

import com.spms.entity.MockTest;
import com.spms.service.MockTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/mocktest")
public class MockTestController {

    @Autowired
    private MockTestService service;

    @GetMapping("/add")
    public String addPage(
            Model model){

        model.addAttribute(
                "test",
                new MockTest()
        );

        return "mocktest/add-test";
    }

    @PostMapping("/save")
    public String saveTest(
            @ModelAttribute MockTest test,
            Model model){

        service.saveTest(test);

        model.addAttribute(
                "success",
                "Test Added Successfully"
        );

        model.addAttribute(
                "test",
                new MockTest()
        );

        return "mocktest/add-test";
    }
}