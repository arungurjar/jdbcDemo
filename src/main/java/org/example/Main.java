package org.example;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/student_db";
        String username = "postgres";
        String password = "postgres@2005";

        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected successfully");

            connection.close();

        }catch(SQLException e){
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }
    }
// jdbc:postgresql://localhost:5432/