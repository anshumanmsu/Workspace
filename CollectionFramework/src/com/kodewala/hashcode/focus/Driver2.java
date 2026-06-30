package com.kodewala.hashcode.focus;

class Person2 extends Object {
    String firstName, lastName;
    
    public Person2(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    @Override
    public boolean equals(Object obj) {
        // We cast the mystery 'obj' into a Person2 and label it 'p'
        Person2 p = (Person2) obj; 
        
        // Now we compare 'this' (me) against 'p' (the other person)
        return this.firstName.equals(p.firstName) && this.lastName.equals(p.lastName);//True and True is True
    }
    
    @Override
    public int hashCode() {
        return this.firstName.hashCode() + this.lastName.hashCode();//Adding first and second number data
    }
}

public class Driver2 {
    public static void main(String[] args) {
        
        Person2 p1 = new Person2("Ajay", "Kumar");
        Person2 p2 = new Person2("Ajay", "Kumar");
        
        System.out.println(p1.equals(p2));
        System.out.println(p1.hashCode() + " " + p2.hashCode());
        
    }
}