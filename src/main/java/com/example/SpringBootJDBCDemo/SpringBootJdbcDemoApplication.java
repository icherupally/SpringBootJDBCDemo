package com.example.SpringBootJDBCDemo;

import com.example.SpringBootJDBCDemo.model.Student;
import com.example.SpringBootJDBCDemo.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootJdbcDemoApplication {

	public static void main(String[] args) {
//let's assume it's a college or school where a new student is getting admission
        //1. we will create student objects and store them in h2 database through layers
        ApplicationContext context= SpringApplication.run(SpringBootJdbcDemoApplication.class, args);

        Student s1 = context.getBean(Student.class);

        s1.setAge(21);
        s1.setName("Indu");
        s1.setRollNo(4);

        StudentService StudentService = context.getBean(StudentService.class);
        StudentService.addStudent(s1);
        System.out.println(StudentService.getAllStudents());


    }


}
