package com.studentmanagementsystem;
import java.sql.*;
import java.util.Scanner;

import com.studentmanagementsystem.util.DatabaseConnection;
import com.studentmanagementsystem.model.Student;
import com.studentmanagementsystem.dao.StudentDAO;

public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        boolean running=true;

        while(running){
            System.out.println("==============================================");
            System.out.println("        STUDENT MANAGEMENT SYSTEM");
            System.out.println("============================================== \n");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student By ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit \n");
            System.out.print("Enter your choice: ");
            int option= Integer.parseInt(sc.nextLine().trim());

            
            switch (option) {
                case 1:
                    try{
                        Student student= createStudent();
                        StudentDAO.addStudent(student);
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }catch(SQLException e){
                        System.out.println("Adding Student to database failed! : " +e.getMessage());
                    }
                    
                    break;

                case 2:
                    try{
                        StudentDAO.viewAllStudents();
                    }catch(SQLException e){
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try{
                        System.out.print("Enter student ID: ");
                        int id= Integer.parseInt(sc.nextLine().trim());
                        if(id<=0){
                        throw new IllegalArgumentException("Student id must be positive");
                        } 
                        StudentDAO.searchStudent(id);
                    } catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }catch(SQLException e){
                        System.out.println(e.getMessage());

                    }
                    break;
                
                case 4:
                    try{
                        Student student= createStudent();
                        int result= StudentDAO.updateStudent(student);
                        if(result==0){
                            throw new IllegalArgumentException("Updating Student failed! : enter exsiting student id");
                        }
                        System.out.println("Student Updated Successfully, Effected rows: "+ result);

                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }catch(SQLException e){
                        System.out.println("Updating Student failed! : " +e.getMessage());
                    }


                    break;

                case 5:
                    try{
                        System.out.print("Enter Student ID: ");
                        int id= Integer.parseInt(sc.nextLine().trim());
                        if(id<=0){
                            throw new IllegalArgumentException("id must be positive");
                        }
                        int result= StudentDAO.deleteStudent(id);
                        if(result==0){
                            throw new IllegalArgumentException("Deleting Student failed! : enter exsiting student id");
                        }
                        System.out.println("Student Successfully Deleted, Effected rows: "+ result);
                        
                    }catch(IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    }catch(SQLException e){
                        System.out.println("Deleting Student failed! : "+e.getMessage());
                    }
                    break;
                
                case 6:
                    running=false;
                    break;

                default:
                    System.out.println("Enter valid option! ");
                    break;
            }
        }
        
        
    }

    public static Student createStudent(){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        int id= Integer.parseInt(sc.nextLine());
        if(id<=0 ){
            throw new IllegalArgumentException("id must be positive number");
        }
       
        System.out.print("Enter Student Name: ");
        String name= sc.nextLine();
        if(name.isEmpty() || !name.matches("[a-zA-Z ]+")){
            throw new IllegalArgumentException("Enter valid name!");
        }
        
        System.out.print("Enter Email: ");
        String email= sc.nextLine();
        if(email.isEmpty()){
            throw new IllegalArgumentException("Enter email");
        }
        System.out.print("Enter Department Name: ");
        String department= sc.nextLine();
        if(department.isEmpty() || !department.matches("[a-zA-Z ]+")){
            throw new IllegalArgumentException("Enter valid department name");
        }

        System.out.print("Enter Semester: ");
        int semester= Integer.parseInt(sc.nextLine());
        if(semester<1 || semester>8){
            throw new IllegalArgumentException("semester must be 1 to 8");
        }
        System.out.print("Enter cgpa: ");
        double cgpa= Double.parseDouble(sc.nextLine());
        if(cgpa<0.00 || cgpa>4.00){
            throw new IllegalArgumentException("cgpa must be in 0.00 to 4.00");
        }

        Student student = new Student(id, name, email, department, semester, cgpa);
        return student;

    }
}