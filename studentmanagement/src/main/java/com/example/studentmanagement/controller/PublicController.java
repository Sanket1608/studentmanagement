package com.example.studentmanagement.controller;

import com.example.studentmanagement.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PublicController {
    private final StudentService service;

    public PublicController(StudentService service) {
        this.service = service;
    }
    
    
    // Public page - only show data
    @GetMapping("/")
    public String publicStudents(Model model) {
        model.addAttribute("students", service.getAll());
        return "public-students";
    }
    
    
    }

