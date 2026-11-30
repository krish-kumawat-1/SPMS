package com.spms.controller;

import com.spms.entity.Application;
import com.spms.entity.Student;
import com.spms.service.ApplicationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import org.springframework.ui.Model;
import java.util.List;

@Controller
@RequestMapping("/application")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/apply/{jobId}")
    public String applyjob(
            @PathVariable Long jobId,
            HttpSession session) {

        Student student =
              (Student) session.getAttribute("student");

        if(student == null) {

            return "redirect:/student/login";
       }

        Application application =
                new Application();

        application.setStudentId(
                student.getId()
        );

        application.setJobId(jobId);

        application.setStatus("Applied");

        applicationService.saveApplication(
                application
        );

        return "redirect:/job/list";
    }
    @GetMapping("/list")
    public String applicationList(
            Model model){

        model.addAttribute(
                "applications",
                applicationService.getAllApplications()
        );

        return "application/application-list";
    }
    @GetMapping("/edit/{id}")
    public String editApplication(
            @PathVariable Long id,
            Model model){

        model.addAttribute(
                "application",
                applicationService
                        .getApplicationById(id)
        );

        return "application/edit-status";
    }
    @PostMapping("/update")
    public String updateApplication(
            @ModelAttribute Application application){

        applicationService
                .updateApplication(application);

        return "redirect:/application/list";
    }
}