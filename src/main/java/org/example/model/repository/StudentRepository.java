package org.example.model.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentRepository {
    String url = "jdbc:postgresql://localhost:5432/student_db";
    String username = "postgres";
    String password = "postgres@2005";

    public void createUser() {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String sql = "INSERT INTO student(name,email,age) VALUES ('Amit','amit@gmail.com',21)";

            int result  = statement.executeUpdate(sql);
            if(result == 1){
                System.out.println("Data inserted successfully");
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
}
