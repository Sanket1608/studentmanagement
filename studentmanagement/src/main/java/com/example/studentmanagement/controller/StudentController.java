// controller/StudentController.java
package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }
    
    @GetMapping("/students")
    public String list(Model model) {
        model.addAttribute("students", service.getAll()); // students attribute => use in students.html page for fetch the data
        return "students"; // students => html page
    }

    @GetMapping("/students/add")
    public String addForm(Model model) {
        model.addAttribute("student", new Student()); // student attribute => use in add_student.html page for storing the data
        return "add_student"; 
    }

    @PostMapping("/students/save")
    public String save(@ModelAttribute Student student) {   // first Student => Model name / Object name[already used], // second studnet => any variable name => 
        service.save(student);
        return "redirect:/admin/students";
    }

    @GetMapping("/students/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("student", service.getById(id)); // student is variable => use same as html page
        return "edit-student";
    }

    @PostMapping("/students/update")
    public String update(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/admin/students";
    }

    @GetMapping("/students/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/students";
    }
       
}
