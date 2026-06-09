package com.example.Salary.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "salary00")
@Data
public class Salary {

    @Id
    private Long employeeId;

    private Double amount;
}