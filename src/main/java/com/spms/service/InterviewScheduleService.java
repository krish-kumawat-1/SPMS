package com.spms.service;

import com.spms.entity.InterviewSchedule;
import com.spms.repository.InterviewScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InterviewScheduleService {

    @Autowired
    private InterviewScheduleRepository repository;

    public void saveInterview(
            InterviewSchedule interview){

        repository.save(interview);
    }
}