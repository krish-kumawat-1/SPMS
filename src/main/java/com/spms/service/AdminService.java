package com.spms.service;

import com.spms.entity.Admin;
import com.spms.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin login(String email,String password){

        return adminRepository.findByEmailAndPassword(email,password);

    }

}