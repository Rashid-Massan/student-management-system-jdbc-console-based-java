package com.studentmanagementsystem.dao;
import com.studentmanagementsystem.model.Student;
import com.studentmanagementsystem.util.DatabaseConnection;
import java.sql.*;

public class StudentDAO {
    public static void addStudent(Student student) throws SQLException{
        String query = "INSERT INTO students VALUES (?,?,?,?,?,?)";
        try(Connection con= DatabaseConnection.getConnection()){
            PreparedStatement ps= con.prepareStatement(query);
            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getFullName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getDepartment());
            ps.setInt(5, student.getSemester());
            ps.setDouble(6, student.getCgpa());
            ps.executeUpdate();
            ps.close();
            System.out.println("Student ID "+student.getStudentId()+" successfully added.");
        }
    }

    public static void viewAllStudents() throws SQLException{
        String sqlQuery= "SELECT * FROM students";
        try(Connection con= DatabaseConnection.getConnection()){
            PreparedStatement ps= con.prepareStatement(sqlQuery);
            ResultSet result= ps.executeQuery();
            System.out.printf("%-8s %-20s %-30s %-15s %-10s %-6s%n",
             "ID", "Name", "Email", "Department", "Semester", "CGPA");
            while(result.next()){
                System.out.printf("%-8d %-20s %-30s %-15s %-10d %-6.2f%n",
                    result.getInt("id"),
                    result.getString("full_name"),
                    result.getString("email"),
                    result.getString("department"),
                    result.getInt("semester"),
                    result.getDouble("cgpa"));
            }
            ps.close();
        }
    }

    public static void searchStudent(int id) throws SQLException{
        String sqlQuery="SELECT * FROM students WHERE id = ?";
        try(Connection con= DatabaseConnection.getConnection()){
            PreparedStatement ps= DatabaseConnection.getConnection().prepareStatement(sqlQuery);
            ps.setInt(1, id);
            ResultSet result= ps.executeQuery();
            if(result.next()){
                System.out.printf("%-8s %-20s %-30s %-15s %-10s %-6s%n",
                 "ID", "Name", "Email", "Department", "Semester", "CGPA");
                System.out.printf("%-8d %-20s %-30s %-15s %-10d %-6.2f%n",
                        result.getInt("id"),
                        result.getString("full_name"),
                        result.getString("email"),
                        result.getString("department"),
                        result.getInt("semester"),
                        result.getDouble("cgpa"));
            }else{
                System.out.println("Student not found.");
            }
            
            ps.close();   
        }
    }

    
    public static int updateStudent(Student student) throws SQLException{ //should returns int
        String sqlQuery="UPDATE students SET full_name = ?, email= ?, department= ?, semester= ?, cgpa= ? WHERE id = ?";
        try(Connection con= DatabaseConnection.getConnection()){
            PreparedStatement ps= con.prepareStatement(sqlQuery);
            ps.setString(1, student.getFullName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getDepartment());
            ps.setInt(4, student.getSemester());
            ps.setDouble(5, student.getCgpa());
            ps.setInt(6, student.getStudentId());
            int result= ps.executeUpdate();
            ps.close();
            return result;
        }
    }

    public static int deleteStudent(int id) throws SQLException{
        String sqlQuery= "DELETE FROM students WHERE id = ?";
        try(Connection con= DatabaseConnection.getConnection()){
            PreparedStatement ps= con.prepareStatement(sqlQuery);
            ps.setInt(1, id);
            int result= ps.executeUpdate();
            ps.close();
            return result;
        }

    }
} 

