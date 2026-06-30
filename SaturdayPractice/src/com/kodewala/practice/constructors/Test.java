package com.kodewala.practice.constructors;

//Online Java Compiler
//Use this editor to write, compile and run your Java code online
class Student {
 int id;
 String name;

 Student(int id, String name) {
     this.id = id;
    this.name = name;
 }

 void display() {
     System.out.println(id + " " + name);
 }
}

public class Test {
 public static void main(String[] args) {
     Student s1 = new Student(1, "Ansh");
     s1.display();
 }
}