package com.university;
public class Main {
    public static void main(String[] args) {
        Student student = new Student();
        student.addGrade(90);
        student.addGrade(85);
        System.out.println("GPA: " + student.calculateGPA());
    }
}
