package com.example.students.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.students.DAO.StudentDAO;
import com.example.students.Model.StudentEntity;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    // Add student
    public StudentEntity addStudent(StudentEntity student) {

        if (dao.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        return dao.save(student);
    }

    // Get all students
    public List<StudentEntity> getAllStudents() {
        return dao.findAll();
    }

    // Get student by ID
    public StudentEntity getStudentById(int id) {
        return dao.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // Update student
    public StudentEntity updateStudent(int id, StudentEntity updatedStudent) {

        StudentEntity existingStudent = getStudentById(id);

        existingStudent.setStudentName(updatedStudent.getStudentName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setPhoneNumber(updatedStudent.getPhoneNumber());
        existingStudent.setDepartment(updatedStudent.getDepartment());
        existingStudent.setYear(updatedStudent.getYear());
        existingStudent.setAdmissionDate(updatedStudent.getAdmissionDate());
        existingStudent.setFeeStatus(updatedStudent.getFeeStatus());

        return dao.save(existingStudent);
    }

    // Delete student
    public String deleteStudent(int id) {
        StudentEntity student = getStudentById(id);
        dao.deleteById(student.getId());

        return "Student deleted successfully";
    }

    // Get students by department
    public List<StudentEntity> getStudentsByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    // Get students by fee status
    public List<StudentEntity> getStudentsByFeeStatus(String feeStatus) {
        return dao.findByFeeStatus(feeStatus);
    }
}