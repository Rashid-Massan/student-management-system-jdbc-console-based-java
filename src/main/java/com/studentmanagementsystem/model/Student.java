package com.studentmanagementsystem.model;

public class Student {
    private int studentId;
    private String fullName;
    private String email;
    private String department;
    private int semester;
    private double cgpa;

    Student(int studentId, String fullName, String email, String department, int semester, double cgpa){
        this.studentId= studentId;
        this.fullName= fullName;
        this.email= email;
        this.department=department;
        this.semester= semester;
        this.cgpa=cgpa;
    };

    public int getStudentId(){
        return studentId;
    }
    public String getFullName(){
        return fullName;
    }
    public String getEmail(){
        return email;
    }
    public String getDepartment(){
        return department;
    }
    public int getSemester(){
        return semester;
    }
    public double getCgpa(){
        return cgpa;
    }

    public void setStudentId(int studentId){
        this.studentId= studentId;
    }
    public void setFullName(String fullName){
        this.fullName=fullName;
    }
    public void setEmail(String email){
        this.email=email;
    }
    public void setDepartment(String department){
        this.department= department;
    }
    public void setSemester(int semester){
        this.semester= semester;
    }
    public void setCgpa(double cgpa){
        this.cgpa= cgpa;
    }
    
    
}
