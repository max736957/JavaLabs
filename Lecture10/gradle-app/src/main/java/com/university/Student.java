package com.university;
import java.util.ArrayList;
import java.util.List;
public class Student {
    private final List<Integer> grades = new ArrayList<>();
    public void addGrade(int grade) { grades.add(grade); }
    public double calculateGPA() {
        return grades.stream().mapToInt(Integer::intValue).average().orElse(0);
    }
}
