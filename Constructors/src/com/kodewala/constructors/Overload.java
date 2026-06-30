package com.kodewala.constructors;

class ConstructorDemo {
    String name;
    String schoolName;
    int rollNo;

    public ConstructorDemo(String name, String schoolName, int rollNo) {
        this.name = name;
        this.schoolName = schoolName;
        this.rollNo = rollNo;
       
    }

    public ConstructorDemo(String name) {
        this(name, "Default School", -1);
       
    }
}

class ScholarshipStudent extends ConstructorDemo {
    double grant;

    public ScholarshipStudent(String name, String school, int roll, int grant) {
        super(name, school, roll);
        this.grant = grant;
   
    }

    void show() {
        System.out.println(" Student Details ");
        System.out.println("Name: " + name);
        System.out.println("School: " + schoolName);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Scholarship: " + grant);
    }
}

public class Overload {
    public static void main(String[] args) {
        ScholarshipStudent s1 = new ScholarshipStudent("Anshuman", "Kodewala Academy", 101, 5000);
        s1.show();
    }
}