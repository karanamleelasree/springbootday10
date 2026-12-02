package com.example.employees.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.employees.Model.EmployeeEntity;
import com.example.employees.Repository.EmployeeRepository;

@Component
public class EmployeeDAO {

    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add or save employee
    public EmployeeEntity save(EmployeeEntity employee) {
        return repository.save(employee);
    }

    // Get all employees
    public List<EmployeeEntity> findAll() {
        return repository.findAll();
    }

    // Get employee by ID
    public Optional<EmployeeEntity> findById(int id) {
        return repository.findById(id);
    }

    // Delete employee
    public void deleteById(int id) {
        repository.deleteById(id);
    }

    // Search by department
    public List<EmployeeEntity> findByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    // Search by designation
    public List<EmployeeEntity> findByDesignation(String designation) {
        return repository.findByDesignationIgnoreCase(designation);
    }

    // Search by salary
    public List<EmployeeEntity> findBySalaryAbove(Double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }

    // Check duplicate email
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public boolean existsByEmailAndIdNot(String email, int id) {
        return repository.existsByEmailAndIdNot(email, id);
    }
}