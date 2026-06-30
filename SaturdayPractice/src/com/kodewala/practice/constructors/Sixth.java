package com.kodewala.practice.constructors;

class Parentt {
    Parentt(int x) {
        System.out.println("Parent Constructor " + x);
    }
}

class Childd extends Parentt {
    Childd() {
        super(10);
        System.out.println("Child Constructor");
    }
}

public class Sixth {
    public static void main(String[] args) {
        new Childd();
    }
}