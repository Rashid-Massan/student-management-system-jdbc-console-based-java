package com.studentmanagementsystem.model;

public class Student {
    private int studentId;
    private String fullName;
    private String email;
    private String department;
    private int semester;
    private double cgpa;

    public Student(int studentId, String fullName, String email, String department, int semester, double cgpa){
        if(studentId<=0){
            throw new IllegalArgumentException("Student ID must be positive");
        }
        this.studentId= studentId;
        if(fullName==null || fullName.isEmpty()){
            throw new IllegalArgumentException("Enter valid student name");
        }
        this.fullName= fullName;
        if(email==null || email.isEmpty()){
            throw new IllegalArgumentException("Enter valid email");
        }
        this.email= email;
        
        if(department==null || department.isEmpty()){
            throw new IllegalArgumentException("Enter valid department name");

        }
        this.department=department;

        if(semester<1 || semester>8){
            throw new IllegalArgumentException("semester must be in 1 to 8");
        }
        this.semester= semester;
        
        if(cgpa<0.00 || cgpa>4.00){
            throw new IllegalArgumentException("cgpa must be in 0.00 to 4.00");

        }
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
