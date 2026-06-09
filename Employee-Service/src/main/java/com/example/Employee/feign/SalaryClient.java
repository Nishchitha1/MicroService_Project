package com.example.Employee.feign;

import com.example.Employee.dto.Salary;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "salary-service")
public interface SalaryClient {

    @GetMapping("/salary/{id}")
    Salary getSalary(@PathVariable("id") Long id);
}