package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.User;
import com.example.studentmanagement.repository.UserRepository;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

//    @PostMapping("/register")
//    public String processRegister(@ModelAttribute User user) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        user.setRole("ROLE_USER"); // default role for new users
//        userRepo.save(user);
//        return "redirect:/login";
//    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboardPage() {
        return "dashboard";
    }

    @GetMapping("/public-students")
    public String publicStudents(Model model, Principal principal) {
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("username", principal.getName());
        return "public-students";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute User user, Model model) {
        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
            model.addAttribute("error", "⚠️ Username already exists!");
            return "register";
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        userRepo.save(user);
        return "redirect:/login";
    }

    
    
    // Role-based redirect after login
    
    @GetMapping("/redirectBasedOnRole")
    public String redirectAfterLogin(Principal principal) {
        User user = userRepo.findByUsername(principal.getName()).get();

        if ("ROLE_ADMIN".equals(user.getRole())) {
            return "redirect:/dashboard";
        } else if ("ROLE_USER".equals(user.getRole())) {
            return "redirect:/public-students";
        }
        return "redirect:/login?error";
    }
 
}
