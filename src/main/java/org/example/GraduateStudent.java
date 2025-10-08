package org.example;

public class GraduateStudent extends Student {

    public GraduateStudent(String name, String email, String studentId) {
        super(name, email, studentId);
    }

    @Override
    public double calculateGPA() {
        if (courseGrades.isEmpty()) return 0.0;

        double totalPoints = 0;
        for (double grade : courseGrades.values()) {
            totalPoints += convertToGPA(grade);
        }
        return totalPoints / courseGrades.size();
    }

    // Convert numeric grade (0–100) to 5.0 GPA scale
    private double convertToGPA(double grade) {
        if (grade >= 90) return 5.0;
        else if (grade >= 80) return 4.5;
        else if (grade >= 70) return 4.0;
        else if (grade >= 60) return 3.0;
        else if (grade >= 50) return 2.0;
        else return 0.0;
    }
}


