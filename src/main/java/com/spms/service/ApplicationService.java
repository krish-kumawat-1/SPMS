package com.spms.service;

import com.spms.entity.Application;
import com.spms.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public void saveApplication(
            Application application){

        applicationRepository.save(application);
    }
    public List<Application> getAllApplications(){

        return applicationRepository.findAll();
    }
    public Application getApplicationById(
            Long id){

        return applicationRepository
                .findById(id)
                .orElse(null);
    }


    public void updateApplication(
            Application application){

        applicationRepository.save(
                application
        );
    }
    public List<Application>
    getApplicationsByStudentId(
            Long studentId){

        return applicationRepository
                .findByStudentId(studentId);
    }
}