package com.kodewala.practice.constructors;

class Demo {
    Demo() {
    	super();
        System.out.println("Default Constructor");
    }

    Demo(int x) {
        this();
        System.out.println("Parameterized Constructor");
    }
}

public class Testee {
    public static void main(String[] args) {
        new Demo(10);
    }
}//output is  Default constructor then Parametarized constructor...
