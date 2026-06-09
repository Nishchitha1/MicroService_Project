package com.example.Department.controller;


import com.example.Department.entity.Department;
import com.example.Department.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentRepository repository;

    @GetMapping("/{id}")
    public Department getDepartment(
            @PathVariable Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found: " + id));
    }
}