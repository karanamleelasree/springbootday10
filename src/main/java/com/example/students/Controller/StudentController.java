package com.example.students.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.students.Model.StudentEntity;
import com.example.students.Service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // 1. Add student
    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    // 2. Get all students
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    // 3. Get student by ID
    @GetMapping("/{id}")
    public StudentEntity getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    // 4. Update student
    @PutMapping("/{id}")
    public StudentEntity updateStudent(
            @PathVariable int id,
            @RequestBody StudentEntity student) {

        return service.updateStudent(id, student);
    }

    // 5. Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return service.deleteStudent(id);
    }

    // 6. Get students by department
    @GetMapping("/department/{department}")
    public List<StudentEntity> getStudentsByDepartment(
            @PathVariable String department) {

        return service.getStudentsByDepartment(department);
    }

    // 7. Get students by fee status
    @GetMapping("/fee-status/{feeStatus}")
    public List<StudentEntity> getStudentsByFeeStatus(
            @PathVariable String feeStatus) {

        return service.getStudentsByFeeStatus(feeStatus);
    }
}