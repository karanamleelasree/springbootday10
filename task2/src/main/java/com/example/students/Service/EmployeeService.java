package com.example.employees.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employees.DAO.EmployeeDAO;
import com.example.employees.Model.EmployeeEntity;

@Service
public class EmployeeService {

    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    // Validate salary
    private void validateSalary(Double salary) {
        if (salary == null || salary <= 0) {
            throw new RuntimeException("Salary must be greater than zero");
        }
    }

    // 1. Add employee
    public EmployeeEntity addEmployee(EmployeeEntity employee) {

        validateSalary(employee.getSalary());

        if (dao.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Employee email already exists");
        }

        return dao.save(employee);
    }

    // 2. Get all employees
    public List<EmployeeEntity> getAllEmployees() {
        return dao.findAll();
    }

    // 3. Get employee by ID
    public EmployeeEntity getEmployeeById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    // 4. Update employee
    public EmployeeEntity updateEmployee(int id, EmployeeEntity updatedEmployee) {

        EmployeeEntity existingEmployee = getEmployeeById(id);

        validateSalary(updatedEmployee.getSalary());

        if (dao.existsByEmailAndIdNot(updatedEmployee.getEmail(), id)) {
            throw new RuntimeException("Email already belongs to another employee");
        }

        existingEmployee.setEmployeeName(updatedEmployee.getEmployeeName());
        existingEmployee.setEmail(updatedEmployee.getEmail());
        existingEmployee.setPhoneNumber(updatedEmployee.getPhoneNumber());
        existingEmployee.setDesignation(updatedEmployee.getDesignation());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setSalary(updatedEmployee.getSalary());
        existingEmployee.setJoiningDate(updatedEmployee.getJoiningDate());
        existingEmployee.setEmploymentStatus(updatedEmployee.getEmploymentStatus());

        return dao.save(existingEmployee);
    }

    // 5. Delete employee
    public String deleteEmployee(int id) {

        EmployeeEntity employee = getEmployeeById(id);

        dao.deleteById(employee.getId());

        return "Employee deleted successfully";
    }

    // 6. Search by department
    public List<EmployeeEntity> getEmployeesByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    // 7. Search by designation
    public List<EmployeeEntity> getEmployeesByDesignation(String designation) {
        return dao.findByDesignation(designation);
    }

    // 8. Search by salary
    public List<EmployeeEntity> getEmployeesBySalaryAbove(Double amount) {

        if (amount < 0) {
            throw new RuntimeException("Salary amount cannot be negative");
        }

        return dao.findBySalaryAbove(amount);
    }
}