package com.kodewala.practice.constructors;

public class Fourth {
    {
        System.out.println("IIB");
    }

    Fourth() {
        System.out.println("Constructor");
    }

    public static void main(String[] args) {
        new Fourth();
        new Fourth();
        new Fourth();//every time object is created iib and constructor runs both...so 3 time both iib and constructor total 6
    }
}