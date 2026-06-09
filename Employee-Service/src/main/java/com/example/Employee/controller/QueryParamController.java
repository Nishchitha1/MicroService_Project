package com.example.Employee.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/query")
public class QueryParamController {

    @GetMapping
    public String getDepartment(@RequestParam int deptId) {
        return "Department Id = " + deptId;
    }
}