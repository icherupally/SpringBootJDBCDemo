package com.example.SpringBootJDBCDemo.repository;

import com.example.SpringBootJDBCDemo.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    //before creating table we need to establish database connection to do that we need
    //jdbc template

    //studentrepository is depending on jdbc template I need to autowire this
    private JdbcTemplate jdbctemplate;
    public void addStudent(Student student)
    {
        // we are not creating any student but adding values so this is error
        System.out.println("Adding student");
        String sql = "insert into student(rollNo, name, age) values (?,?,?)";
        int rows= jdbctemplate.update(sql, student.getAge(),student.getName(),student.getRollNo());
        System.out.println(rows);
        System.out.println("student added");
    }

    public JdbcTemplate getJdbctemplate() {
        return jdbctemplate;
    }

    @Autowired
    public void setJdbctemplate(JdbcTemplate jdbctemplate) {
        this.jdbctemplate = jdbctemplate;
    }

    public List<Student> findAllStudents() {
        String sql = "select * from student";
        RowMapper rowMapper = new RowMapper() {
            //rowmapper is used to collect students in a list
            // it implements maprow method to call each student and store as list in resultset
            @Override
            public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
                Student student = new Student();
                student.setRollNo(rs.getInt("rollNo"));
                student.setAge(rs.getInt("age"));
                student.setName(rs.getString("name"));
                return student;
            }
        };
        List<Student> students = jdbctemplate.query(sql,rowMapper);
        return students;
    }
}
