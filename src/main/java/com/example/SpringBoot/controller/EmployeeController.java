package com.example.SpringBoot.controller;



import com.example.SpringBoot.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getAllEmployees() {
        return List.of(
                new Employee(1, "Reshma", 50000),
                new Employee(2, "Rinky", 45000),
                new Employee(3, "Sony", 55000)
        );
    }
}