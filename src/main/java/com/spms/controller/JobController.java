package com.spms.controller;

import com.spms.entity.Job;
import com.spms.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/job")
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping("/add")
    public String addJobPage(Model model) {

        model.addAttribute("job", new Job());

        return "job/add-job";
    }

    @PostMapping("/save")
    public String saveJob(
            @ModelAttribute Job job,
            Model model) {

        jobService.saveJob(job);

        model.addAttribute(
                "success",
                "Job Added Successfully"
        );

        model.addAttribute(
                "job",
                new Job()
        );

        return "job/add-job";
    }
    @GetMapping("/list")
    public String jobList(Model model){

        model.addAttribute(
                "jobs",
                jobService.getAllJobs()
        );

        return "job/job-list";
    }
}