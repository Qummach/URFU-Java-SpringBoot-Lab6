package com.example.javalab6.controller;

import com.example.javalab6.entity.Student;
import com.example.javalab6.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<Map<String, Object>> allStudents() {
        try {
            List<Student> allStudents = studentService.getAllStudents();
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Students have been successfully found",
                    "data", allStudents
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Students not found: " + e.getMessage()
            ));
        }
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Map<String, Object>> getStudent(@PathVariable("id") int id) {
        try {
            Student foundStudent = studentService.getStudent(id);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Student successfully found",
                    "data", foundStudent
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Student not found: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/students")
    public ResponseEntity<Map<String, Object>> saveStudent(@RequestBody Student student) {
        try {
            Student savedStudent = studentService.saveStudent(student);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "success", true,
                    "message", "Student created",
                    "data", savedStudent
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Failed to create student: " + e.getMessage()
            ));
        }
    }

    @PutMapping("/students")
    public ResponseEntity<Map<String, Object>> updateStudent(@RequestBody Student student) {
        try {
            Student updatedStudent = studentService.saveStudent(student);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Student successfully updated",
                    "data", updatedStudent
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Error updating student: " + e.getMessage()
            ));
        }
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(@PathVariable("id") int id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Student successfully deleted"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Student with ID " + id + " not found"
            ));
        }
    }
}
