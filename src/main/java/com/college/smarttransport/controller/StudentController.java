
package com.college.smarttransport.controller;

import com.college.smarttransport.entity.Student;
import com.college.smarttransport.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Register Student
    @PostMapping("/register")
    public Student registerStudent(@RequestBody Student student) {
        return studentService.registerStudent(student);
    }

    // Get All Students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Update Student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    // Delete Student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully!";
    }

    // Student Login
    @PostMapping("/login")
    public String loginStudent(@RequestBody Student loginStudent) {

        List<Student> students = studentService.getAllStudents();

        for (Student student : students) {

            if (student.getStudentId().equals(loginStudent.getStudentId())
                    && student.getPassword().equals(loginStudent.getPassword())) {

                return "Login successful! Welcome " + student.getName();
            }
        }

        return "Invalid Student ID or Password";
    }
}
