package com.example.Department.service;

import com.example.Department.entity.Department;
import com.example.Department.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository repository;

    public Department getDepartment(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department Not Found" +id));
    }
}