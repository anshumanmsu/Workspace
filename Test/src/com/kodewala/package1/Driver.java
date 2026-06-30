package com.kodewala.package1;

class Person {

    private String name;

    // SIB
    static {
        System.out.println("Person SIB");
    }

    // IIB
    {
        System.out.println("Person IIB");
    }

    // Default Constructor
    Person() {
        System.out.println("Person Default Constructor");
    }

    // Parameterized Constructor
    Person(String name) {
        this.name = name; // this keyword
        System.out.println("Person Parameterized Constructor");
    }

    void display() {
        System.out.println("Name : " + name);
    }
}

class Employee extends Person {

    private int salary;

    // SIB
    static {
        System.out.println("Employee SIB");
    }

    // IIB
    {
        System.out.println("Employee IIB");
    }

    // Default Constructor
    Employee() {
        this("Anshuman", 50000); // this()
        System.out.println("Employee Default Constructor");
    }

    // Parameterized Constructor
    Employee(String name, int salary) {

        super(name); // super()

        this.salary = salary; // this keyword

        System.out.println("Employee Parameterized Constructor");
    }

    void displayEmployee() {

        super.display(); // super.method()

        System.out.println("Salary : " + salary);
    }
}

public class Driver {

    public static void main(String[] args) {

        System.out.println("Main Started");

        Employee e1 = new Employee();

        System.out.println();

        e1.displayEmployee();

        System.out.println();

        Employee e2 = new Employee("Rahul", 70000);

        e2.displayEmployee();

        System.out.println();

        System.out.println("Main Ended");
    }
}