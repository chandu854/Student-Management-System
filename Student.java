package com.sms.model;

public class Student {
    private int id;
    private String name;
    private String department;
    private String email;
    private String phoneNumber;
    private double cgpa;

    public Student() {
    }

    public Student(int id, String name, String department, String email, String phoneNumber, double cgpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.cgpa = cgpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return String.format("%-8d %-20s %-15s %-25s %-15s %.2f",
                id, name, department, email, phoneNumber, cgpa);
    }
}
