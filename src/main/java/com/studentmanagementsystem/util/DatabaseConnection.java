package com.studentmanagementsystem.util;

import java.sql.*;
public class DatabaseConnection {
    private static String serverUrl= "jdbc:postgresql://localhost:5432/postgres";
    private static String uname= "postgres";
    private static String pass= System.getenv("DB_PASSWORD");
    private static String databaseUrl="jdbc:postgresql://localhost:5432/student_management";

    public static Connection getConnection(){

        
        try(Connection con= DriverManager.getConnection(serverUrl, uname, pass)){
            try(Statement statement = con.createStatement()){
                statement.executeUpdate("CREATE DATABASE student_management");
            }catch(SQLException e){
                if(!"42P04".equals(e.getSQLState())){
                    throw e;
                };
            }
        }catch(SQLException e){
            throw new RuntimeException("Database connection failed", e);
        }

        try{
            Connection connection= DriverManager.getConnection(databaseUrl, uname, pass);
            Statement statement= connection.createStatement();
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS students (id SERIAL PRIMARY KEY, full_name VARCHAR(100) NOT NULL, email VARCHAR(150) UNIQUE NOT NULL, department VARCHAR(100) NOT NULL, semester INT NOT NULL, cgpa DECIMAL(3,2) CHECK(cgpa BETWEEN 0 AND 4));");
            statement.close();
            return connection;

        } catch(SQLException e){
            throw new RuntimeException("Database connection failed", e);
        

        }

    }


    
}
