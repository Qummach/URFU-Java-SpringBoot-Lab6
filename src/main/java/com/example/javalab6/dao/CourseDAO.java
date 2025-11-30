package com.example.javalab6.dao;

import com.example.javalab6.entity.Course;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseDAO {
    List<Course> getAllCourses();
    Course saveCourse(Course course);
    Course getCourse(int id);
    void deleteCourse(int id);
}
