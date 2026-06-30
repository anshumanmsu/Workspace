package com.kodewala.constructors;



class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }

    void display() {
        sound();        // Calls Dog's sound()
        super.sound();  // Calls Animal's sound()
    }
}

public class Demo {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}