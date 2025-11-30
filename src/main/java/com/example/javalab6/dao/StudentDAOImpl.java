package com.example.javalab6.dao;

import com.example.javalab6.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Slf4j
@Repository
public class StudentDAOImpl implements StudentDAO {
    @Autowired
    private EntityManager entityManger;

    @Override
    public List<Student> getAllStudents() {
        Query query = entityManger.createQuery("from Student");
        List<Student> allStudent = query.getResultList();
        log.info("getAllStudents" + allStudent);
        return allStudent;
    }

    @Override
    public Student saveStudent(Student student) {
        return entityManger.merge(student);
    }

    @Override
    public Student getStudent(int id) {
        return entityManger.find(Student.class, id);
    }

    @Override
    public void deleteStudent(int id) {
        Query query = entityManger.createQuery("delete from Student " + " where id =:studentId");
        query.setParameter("studentId", id);
        query.executeUpdate();
    }
}
