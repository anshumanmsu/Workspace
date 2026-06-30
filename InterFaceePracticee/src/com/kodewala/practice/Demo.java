package com.kodewala.practice;

interface TestCheck {

    default void runTest() {
        System.out.println(helper());
    }

    private String helper() {
        return "Java 9+ feature working!";
    }
}

class Demo implements TestCheck {
    public static void main(String[] args) {
        Demo d = new Demo();
        d.runTest();
    }
}
