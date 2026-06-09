package com.example.Salary.controller;

import com.example.Salary.entity.Salary;
import com.example.Salary.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/salary")
public class SalaryController {

    @Autowired
    private SalaryService service;

    @GetMapping("/{id}")
    public Salary getSalary(
            @PathVariable Long id) {

        return service.getSalary(id);
    }
}