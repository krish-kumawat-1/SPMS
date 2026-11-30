package com.spms.controller;

import com.spms.entity.InterviewSchedule;
import com.spms.service.InterviewScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/interview")
public class InterviewScheduleController {

    @Autowired
    private InterviewScheduleService service;

    @GetMapping("/add")
    public String addInterviewPage(
            Model model) {

        model.addAttribute(
                "interview",
                new InterviewSchedule()
        );

        return "interview/add-interview";
    }

    @PostMapping("/save")
    public String saveInterview(
            @ModelAttribute InterviewSchedule interview,
            Model model) {

        service.saveInterview(interview);

        model.addAttribute(
                "success",
                "Interview Scheduled Successfully"
        );

        model.addAttribute(
                "interview",
                new InterviewSchedule()
        );

        return "interview/add-interview";
    }
}