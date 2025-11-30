package com.example.javalab6.service;

import com.example.javalab6.entity.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CourseService {
    List<Course> getAllCourses();
    Course getCourse(int id);
    Course saveCourse(Course course);
    boolean deleteCourse(int id);
}
