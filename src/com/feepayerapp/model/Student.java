package com.feepayerapp.model;

public class Student {
    private String rollNo;
    private String name;
    private String course;
    private double totalFee;
    private double paidFee;

    public Student(String rollNo, String name, String course, double totalFee, double paidFee) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.totalFee = totalFee;
        this.paidFee = paidFee;
    }

    // Getters and Setters
    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getTotalFee() { return totalFee; }
    public double getPaidFee() { return paidFee; }
    public double getPendingDues() { return totalFee - paidFee; }
}
