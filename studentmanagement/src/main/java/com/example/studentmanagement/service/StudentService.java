// service/StudentService.java
package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {		
    private final StudentRepository repo; // repo as variable

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {   // entity class name Student
    	return repo.findAll(); 
    }
    public void save(Student s) { 
    	repo.save(s); 
    }
    public Student getById(Long id) { 
    	return repo.findById(id).orElse(null); 
    }
    public void delete(Long id) { 
    	repo.deleteById(id); 
    }
}
