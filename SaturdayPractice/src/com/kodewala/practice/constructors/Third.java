package com.kodewala.practice.constructors;

public class Third {
    {
        System.out.println("IIB");
    }

    Third() {
        System.out.println("Constructor");
    }

    public static void main(String[] args) {
        new Third();
    }
}