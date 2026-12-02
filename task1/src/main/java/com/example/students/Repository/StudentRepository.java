package com.example.students.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.students.Model.StudentEntity;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

    List<StudentEntity> findByDepartmentIgnoreCase(String department);

    List<StudentEntity> findByFeeStatusIgnoreCase(String feeStatus);

    boolean existsByEmail(String email);
}