package com.example.Salary.repository;

import com.example.Salary.entity.Salary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalaryRepository
        extends JpaRepository<Salary, Long> {
}