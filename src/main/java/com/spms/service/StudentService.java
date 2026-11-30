package com.spms.service;

import com.spms.entity.Student;
import com.spms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public boolean registerStudent(Student student) {

        Student existing =
                studentRepository.findByEmail(student.getEmail());

        if (existing != null) {
            return false;
        }

        studentRepository.save(student);

        return true;
    }

    public Student login(String email, String password) {

        return studentRepository
                .findByEmailAndPassword(email, password);
    }

    public Student getStudentById(Long id){

        return studentRepository
                .findById(id)
                .orElse(null);
    }
    public void updateStudent(Student student) {

        studentRepository.save(student);
    }
}