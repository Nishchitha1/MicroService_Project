package com.example.Salary.service;

import com.example.Salary.entity.Salary;
import com.example.Salary.repository.SalaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaryService {

    @Autowired
    private SalaryRepository repository;

    public Salary getSalary(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Salary not found: " + id));
    }
}