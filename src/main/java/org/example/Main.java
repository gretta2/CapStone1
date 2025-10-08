package org.example;

public class Main {
    public static void main(String[] args) {
        GraduateStudent grad = new GraduateStudent("gretta", "gretta@mail.com", "G1001");
        grad.addCourseGrade("physics", 88);
        grad.addCourseGrade("maths", 92);

        UndergraduateStudent undergrad = new UndergraduateStudent("Bob", "bob@mail.com", "U2001");
        undergrad.addCourseGrade("Math", 75);
        undergrad.addCourseGrade("History", 85);

        System.out.println(grad);
        System.out.println(undergrad);
    }
}
