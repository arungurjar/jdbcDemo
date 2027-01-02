package org.example.model.repository;

import org.example.model.Student;

import java.sql.*;

public class StudentRepository {
    String url = "jdbc:postgresql://localhost:5432/student_db";
    String username = "postgres";
    String password = "postgres@2005";

    public void createStudent(Student student) {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String sql = """
                            INSERT INTO student(name,email,age)
                         VALUES ('%s','%s','%d')
                                 """.formatted(student.getName(),student.getEmail(),student.getAge());
                    ;

            int result  = statement.executeUpdate(sql);
            if(result == 1){
                System.out.println("Student inserted successfully");
            }else{
                System.out.println("insertion failed");
            }

            connection.close();

        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    public void updateStudent(){
        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String sql = "UPDATE student SET age = 23"+
                    " WHERE id = 3";

            int result  = statement.executeUpdate(sql);
            if(result == 1){
                System.out.println("update operation successfully");
            }else{
                System.out.println("updation  failed");
            }

            connection.close();

        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    public void deleteStudent(){
        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String sql = "DELETE FROM student WHERE id = 1";

            int result  = statement.executeUpdate(sql);
            if(result == 1){
                System.out.println("delete operation successfully");
            }else{
                System.out.println("deletion  failed");
            }

            connection.close();

        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    public void findStudentById(){
        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String sql = "SELECT id,name,email,age "+
                    "FROM student WHERE id = 3 ";

           ResultSet resultSet =  statement.executeQuery(sql);

           resultSet.next();

            Student student = mapRow(resultSet);
            System.out.println(student);
            connection.close();

        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    public void completeCrud(){
        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String sql = "SELECT id,name,email,age FROM student WHERE id = 3";

            boolean result = statement.execute(sql);

            if(result){
                ResultSet resultSet = statement.getResultSet();
            }else{
                int rawAffected = statement.getUpdateCount();
            }

            connection.close();

        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    private Student mapRow(ResultSet resultSet)throws SQLException{
        Student student = new Student();

        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));
        return student;
    }
}
