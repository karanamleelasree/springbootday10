package com.example.students.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.students.Model.StudentEntity;
import com.example.students.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentEntity save(StudentEntity student) {
        return repository.save(student);
    }

    public List<StudentEntity> findAll() {
        return repository.findAll();
    }

    public Optional<StudentEntity> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<StudentEntity> findByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<StudentEntity> findByFeeStatus(String feeStatus) {
        return repository.findByFeeStatusIgnoreCase(feeStatus);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }
}