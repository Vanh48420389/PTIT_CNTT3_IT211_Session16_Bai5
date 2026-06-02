package org.example.it211_session16_bai2.controller;

import org.example.it211_session16_bai2.model.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return Arrays.asList(
                new Employee(1L, "Nguyen Van A", 5000),
                new Employee(2L, "Le Thi B", 6000),
                new Employee(3L, "Tran Van C", 7000)
        );
    }
}