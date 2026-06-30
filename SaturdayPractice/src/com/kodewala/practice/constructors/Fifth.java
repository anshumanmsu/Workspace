package com.kodewala.practice.constructors;

class Parent {
    Parent() {
        System.out.println("Parent Constructor");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child Constructor");
    }
}

public class Fifth {
    public static void main(String[] args) {
        new Child();
    }
}