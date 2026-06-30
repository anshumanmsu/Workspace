package com.kodewala.practice.constructors;

class UniversityStudent {
    String name;
    String major;
    int enrollmentYear;

    // Constructor A (Main Constructor)
    UniversityStudent(String name, String major, int enrollmentYear) {
        this.name = name;
        this.major = major;
        this.enrollmentYear = enrollmentYear;
    }

    // Constructor B (2 parameters)
    UniversityStudent(String name, String major) {
        this(name, major, 2026); // calls Constructor A
    }

    // Constructor C (Default)
    UniversityStudent() {
        this("Unknown", "Undecided", 2026); // calls Constructor A
    }

    void display() {
        System.out.println(name + " | " + major + " | " + enrollmentYear);
    }
}

public class Testt {
    public static void main(String[] args) {

        // Using Constructor A
        UniversityStudent s1 = new UniversityStudent("Ansh", "Computer Science", 2023);

        // Using Constructor B
        UniversityStudent s2 = new UniversityStudent("Ravi", "Mechanical");

        // Using Constructor C
        UniversityStudent s3 = new UniversityStudent();

        s1.display();
        s2.display();
        s3.display();
    }
}