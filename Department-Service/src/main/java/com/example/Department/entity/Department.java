package com.example.Department.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "department01")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Department {

    @Id
    private Long deptId;

    private String deptName;
}