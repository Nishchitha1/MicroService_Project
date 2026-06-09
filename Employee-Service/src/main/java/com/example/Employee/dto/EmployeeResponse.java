package com.example.Employee.dto;

import com.example.Employee.entity.Employee;
import lombok.Data;

@Data
public class EmployeeResponse {

    private Employee employee;
    private Department department;
    private Salary salary;
}