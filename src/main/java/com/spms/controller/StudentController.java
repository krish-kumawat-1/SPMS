package com.spms.controller;

import com.spms.entity.Student;
import com.spms.service.StudentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.spms.service.ApplicationService;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;
    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("student", new Student());
        return "student/register";
    }

    @PostMapping("/register")
    public String registerStudent(
            @ModelAttribute Student student,
            Model model) {

        boolean saved = studentService.registerStudent(student);

        if (saved) {
            model.addAttribute("success", "Registration Successful");
        } else {
            model.addAttribute("error", "Email Already Exists");
        }

        return "redirect:/student/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "student/login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        Student student =
                studentService.login(email, password);

        if (student != null) {

            session.setAttribute("student", student);

            return "redirect:/student/dashboard";
        }

        model.addAttribute(
                "error",
                "Invalid Email Or Password"
        );

        return "student/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute("student");

        if(student == null){

            return "redirect:/student/login";
        }

        int applicationCount =
                applicationService
                        .getApplicationsByStudentId(
                                student.getId()
                        ).size();

        model.addAttribute(
                "student",
                student
        );

        model.addAttribute(
                "applicationCount",
                applicationCount
        );

        return "student/dashboard";
    }
    @GetMapping("/profile")
    public String profile(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute("student");

        if (student == null) {
            return "redirect:/student/login";
        }

        Student dbStudent =
                studentService.getStudentById(
                        student.getId()
                );

        model.addAttribute(
                "student",
                dbStudent
        );

        return "student/profile";
    }
    @GetMapping("/edit-profile")
    public String editProfile(
            HttpSession session,
            Model model) {

        Student student =
                (Student) session.getAttribute("student");

        if (student == null) {

            return "redirect:/student/login";
        }

        model.addAttribute(
                "student",
                studentService.getStudentById(
                        student.getId()
                )
        );

        return "student/edit-profile";
    }

    @PostMapping("/update-profile")
    public String updateProfile(
            @ModelAttribute Student student,
            HttpSession session) {

        studentService.updateStudent(student);

        session.setAttribute(
                "student",
                student
        );

        return "redirect:/student/profile";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/student/login";
    }
}