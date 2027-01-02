package org.example.model.repository;

import org.example.model.Student;

import java.sql.*;

public class StudentRepository {
    String url = "jdbc:postgresql://localhost:5432/student_db";
    String username = "postgres";
    String password = "postgres@2005";

    public void createStudent(Student student) {
        String sql = """
                                INSERT INTO student(name,email,age) 
                                VALUES(?,?,?)
                                """;
        try( Connection connection = DriverManager.getConnection(url, username, password);
                /* try wit resources method in which fields/statements
              that need to be closed and uses finally block and try catch inside finally get closed without any extra code blocks */

             PreparedStatement preparedStatement = connection.prepareStatement(sql);)
        {

         preparedStatement.setString(1,student.getName());
         preparedStatement.setString(2,student.getEmail());
         preparedStatement.setInt(3,student.getAge());

            int rowAffected = preparedStatement.executeUpdate();
            if(rowAffected == 1){
                System.out.println("Student created successfully");
            }else{
                System.out.println("creation of student failed");
            }

        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    public void updateStudent(Student student ,Long id){

        String sql = """
                        UPDATE student SET 
                                           name =?,
                                           email=?,
                                           age=?
                        WHERE id =?
""";
        try ( Connection connection = DriverManager.getConnection(url, username, password);

              PreparedStatement preparedStatement = connection.prepareStatement(sql);)
        {

            preparedStatement.setString(1,student.getName());
            preparedStatement.setString(2,student.getEmail());
            preparedStatement.setInt(3,student.getAge());
            preparedStatement.setLong(4,student.getId());

            int rowAffected  = preparedStatement.executeUpdate();
            if(rowAffected == 1){
                System.out.println("update operation successfully");
            }else{
                System.out.println("updation  failed");
            }



        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    public void deleteStudent(Student student ,Long id){
        String sql = """
                DELETE FROM student WHERE id = ?
                """;
        try (Connection connection = DriverManager.getConnection(url, username, password);

             PreparedStatement preparedStatement = connection.prepareStatement(sql);)
        {
            preparedStatement.setLong(1,id);

            int rowAffected  = preparedStatement.executeUpdate();
            if(rowAffected == 1){
                System.out.println("delete operation successfully");
            }else{
                System.out.println("deletion  failed");
            }



        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }

    public void findStudentById(Long id){

        String sql = """
                SELECT id,name,email,age "+
                "FROM student WHERE id = ? 
                        """;
        try( Connection connection = DriverManager.getConnection(url, username, password);

             PreparedStatement preparedStatement = connection.prepareStatement(sql);)
        {
            preparedStatement.setLong(1,id);

            try(ResultSet resultSet =  preparedStatement.executeQuery();
            ) {
                if(resultSet.next()) {

                    Student student = mapRow(resultSet);
                    System.out.println(student);
                }
            }
        } catch (
                SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }


    public void getAllStudents(){

        String sql = """
                SELECT id,name,email,age FROM student 
                        """;
        try( Connection connection = DriverManager.getConnection(url, username, password);

             PreparedStatement preparedStatement = connection.prepareStatement(sql);)
        {


            try(ResultSet resultSet =  preparedStatement.executeQuery();
            ) {
                while(resultSet.next()) {

                    Student student = mapRow(resultSet);
                    System.out.println(student);
                }
            }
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
