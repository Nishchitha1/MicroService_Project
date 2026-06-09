package com.example.Employee.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/path")
public class PathVariableController {

    @GetMapping("/{id}")
    public String getEmployee(@PathVariable int id) {
        return "Employee Id = " + id;
    }
}