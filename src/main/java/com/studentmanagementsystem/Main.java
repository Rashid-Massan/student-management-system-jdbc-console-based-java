package com.studentmanagementsystem;
import java.sql.*;

import com.studentmanagementsystem.util.DatabaseConnection;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        try{
            Connection connection = DatabaseConnection.getConnection();
            connection.close();
        }catch(SQLException e){
            
        }
        
    }
}