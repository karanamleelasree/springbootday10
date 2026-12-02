package com.example.employees.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.employees.Model.EmployeeEntity;

@Repository
public interface EmployeeRepository
        extends JpaRepository<EmployeeEntity, Integer> {

    // Search employees by department
    List<EmployeeEntity> findByDepartmentIgnoreCase(String department);

    // Search employees by designation
    List<EmployeeEntity> findByDesignationIgnoreCase(String designation);

    // Find employees earning above a salary
    List<EmployeeEntity> findBySalaryGreaterThan(Double amount);

    // Check duplicate email
    boolean existsByEmail(String email);

    // Check duplicate email during update, excluding current employee
    boolean existsByEmailAndIdNot(String email, int id);
}