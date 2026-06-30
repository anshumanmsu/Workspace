package com.kodewala.constructors;


class Parent {
 String eyeColor;

 
 Parent(String color) {
     this.eyeColor = color;
     System.out.println("Parent part created with " + color + " eyes.");
 }
}

class Child extends Parent {
 String name;


 Child(String name, String color) {
  
     super(color); 
     this.name = name;
     System.out.println("Child part created: " + name);
 }
}

 class Main {
 public static void main(String[] args) {
     Child myChild = new Child("Junior", "Blue");
 }
}