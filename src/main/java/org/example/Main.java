package org.example;


import org.example.model.Student;
import org.example.model.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        StudentRepository studentRepository = new StudentRepository();

        Student student = new Student("Ayush","ayush@gmail.com",21);
      //  studentRepository.createStudent(student);
        studentRepository.createStudent(new Student("Kapli","kp@gmail.com",23));

      //  studentRepository.createUser();

      //  studentRepository.updateUser();
      //  studentRepository.deleteUser();
       // studentRepository.findUserById();

    }
    }
// jdbc:postgresql://localhost:5432/