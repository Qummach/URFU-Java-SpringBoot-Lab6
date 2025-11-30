package com.example.javalab6.controller;

import com.example.javalab6.entity.Course;
import com.example.javalab6.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping("/courses")
    public ResponseEntity<Map<String, Object>> allCourses() {
        try {
            List<Course> courses = courseService.getAllCourses();
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Courses retrieved successfully",
                    "data", courses
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "success", false,
                    "message", "Failed to retrieve courses: " + e.getMessage()
            ));
        }
    }

    @GetMapping("/courses/{id}")
    public ResponseEntity<Map<String, Object>> getCourse(@PathVariable("id") Integer id) {
        try {
            Course course = courseService.getCourse(id);
            if (course != null) {
                return ResponseEntity.ok(Map.of(
                        "success", true,
                        "message", "Course found",
                        "data", course
                ));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "success", false,
                        "message", "Course with ID " + id + " not found"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "success", false,
                    "message", "Error retrieving course: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/courses")
    public ResponseEntity<Map<String, Object>> saveCourse(@RequestBody Course course) {
        try {
            Course saved = courseService.saveCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "success", true,
                    "message", "Course created",
                    "data", saved
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Failed to create course: " + e.getMessage()
            ));
        }
    }

    @PutMapping("/courses")
    public ResponseEntity<Map<String, Object>> updateCourse(@RequestBody Course course) {
        try {
            Course updated = courseService.saveCourse(course);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Course updated",
                    "data", updated
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Failed to update course: " + e.getMessage()
            ));
        }
    }

    @DeleteMapping("/courses/{id}")
    public ResponseEntity<Map<String, Object>> deleteCourse(@PathVariable("id") Integer id) {
        try {
            boolean deleted = courseService.deleteCourse(id);
            if (deleted) {
                return ResponseEntity.ok(Map.of(
                        "success", true,
                        "message", "Course deleted successfully"
                ));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "success", false,
                        "message", "Course with ID " + id + " not found"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "success", false,
                    "message", "Error deleting course: " + e.getMessage()
            ));
        }
    }
}
