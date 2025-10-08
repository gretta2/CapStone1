package org.example;

import java.util.HashMap;
import java.util.Map;

public abstract class Student extends Person {
    private String studentId;
    protected Map<String, Double> courseGrades; // courseName -> grade (percentage)

    public Student(String name, String email, String studentId) {
        super(name, email);
        this.studentId = studentId;
        this.courseGrades = new HashMap<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // Add a grade for a course (0–100)
    public void addCourseGrade(String courseName, double grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        courseGrades.put(courseName, grade);
    }

    // Abstract GPA calculation (each subclass implements its own)
    public abstract double calculateGPA();

    @Override
    public String toString() {
        return "Student[" +
                "name=" + getName() +
                ", email=" + getEmail() +
                ", studentId=" + studentId +
                ", GPA=" + calculateGPA() +
                ']';
    }
}
