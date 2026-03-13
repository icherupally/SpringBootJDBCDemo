package com.example.SpringBootJDBCDemo.service;

import com.example.SpringBootJDBCDemo.model.Student;
import com.example.SpringBootJDBCDemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private StudentRepository StudentRepository;

    public StudentRepository getStudentRepository() {
        return StudentRepository;
    }

    @Autowired//making a setter injection here
    public void setStudentRepository(StudentRepository studentRepository) {
        StudentRepository = studentRepository;
    }

    public void addStudent(Student s){
        System.out.println("elligibility for adding student");
        StudentRepository.addStudent(s);
    }
    public List<Student> getAllStudents() {
        return StudentRepository.findAllStudents();
    }

}
