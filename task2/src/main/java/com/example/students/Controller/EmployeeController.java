package com.example.employees.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.employees.Model.EmployeeEntity;
import com.example.employees.Service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // 1. Add employee
    @PostMapping
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee) {
        return service.addEmployee(employee);
    }

    // 2. Get all employees
    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return service.getAllEmployees();
    }

    // 3. Get employee by ID
    @GetMapping("/{id}")
    public EmployeeEntity getEmployeeById(@PathVariable int id) {
        return service.getEmployeeById(id);
    }

    // 4. Update employee
    @PutMapping("/{id}")
    public EmployeeEntity updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeEntity employee) {

        return service.updateEmployee(id, employee);
    }

    // 5. Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.deleteEmployee(id);
    }

    // 6. Get employees by department
    @GetMapping("/department/{department}")
    public List<EmployeeEntity> getEmployeesByDepartment(
            @PathVariable String department) {

        return service.getEmployeesByDepartment(department);
    }

    // 7. Get employees by designation
    @GetMapping("/designation/{designation}")
    public List<EmployeeEntity> getEmployeesByDesignation(
            @PathVariable String designation) {

        return service.getEmployeesByDesignation(designation);
    }

    // 8. Get employees earning above salary
    @GetMapping("/salary/above/{amount}")
    public List<EmployeeEntity> getEmployeesBySalaryAbove(
            @PathVariable Double amount) {

        return service.getEmployeesBySalaryAbove(amount);
    }
}