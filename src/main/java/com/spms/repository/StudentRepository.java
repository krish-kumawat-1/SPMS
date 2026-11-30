package com.spms.repository;

import com.spms.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

    Student findByEmail(String email);

    Student findByEmailAndPassword(
            String email,
            String password
    );
    Student findById(long id);

}