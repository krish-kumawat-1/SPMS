package com.spms.repository;

import com.spms.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {

    Admin findByEmailAndPassword(String email,String password);

}