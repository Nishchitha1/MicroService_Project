//package com.example.Employee.controller;
//
//
//import com.example.Employee.dto.Department;
//import com.example.Employee.dto.EmployeeResponse;
//import com.example.Employee.dto.Salary;
//import com.example.Employee.entity.Employee;
//import com.example.Employee.feign.DepartmentClient;
//import com.example.Employee.feign.SalaryClient;
//import com.example.Employee.repository.EmployeeRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/employees")
//public class EmployeeController {
//
//    @Autowired
//    private EmployeeRepository employeeRepository;
//
//    @Autowired
//    private DepartmentClient departmentClient;
//
//    @Autowired
//    private SalaryClient salaryClient;
//
//    @GetMapping("/{id}")
//    public EmployeeResponse getEmployee(
//            @PathVariable Long id) {
//
//        Employee employee =
//                employeeRepository.findById(id).orElseThrow();
//
//        Department department =
//                departmentClient.getDepartment(
//                        employee.getDeptId());
//
//        Salary salary =
//                salaryClient.getSalary(
//                        employee.getEmpId());
//
//        EmployeeResponse response =
//                new EmployeeResponse();
//
//        response.setEmployee(employee);
//        response.setDepartment(department);
//        response.setSalary(salary);
//
//        return response;
//    }
//}

package com.example.Employee.controller;

import com.example.Employee.dto.Department;
import com.example.Employee.dto.EmployeeResponse;
import com.example.Employee.dto.Salary;
import com.example.Employee.entity.Employee;
import com.example.Employee.feign.DepartmentClient;
import com.example.Employee.feign.SalaryClient;
import com.example.Employee.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentClient departmentClient;

    @Autowired
    private SalaryClient salaryClient;

    // PATH VARIABLE EXAMPLE
    // URL: http://localhost:8083/employees/1
    @GetMapping("/{id}")
    public EmployeeResponse getEmployee(@PathVariable Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Employee not found"));

        Department department =
                departmentClient.getDepartment(employee.getDeptId());

        Salary salary =
                salaryClient.getSalary(employee.getEmpId());

        EmployeeResponse response =
                new EmployeeResponse();

        response.setEmployee(employee);
        response.setDepartment(department);
        response.setSalary(salary);

        return response;
    }

    // QUERY PARAM EXAMPLE
    // URL: http://localhost:8083/employees?deptId=1
    @GetMapping
    public String getEmployeeByDept(
            @RequestParam Long deptId) {

        return "Department Id = " + deptId;
    }
}