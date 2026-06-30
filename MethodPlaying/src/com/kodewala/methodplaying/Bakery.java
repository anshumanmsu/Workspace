package com.kodewala.methodplaying;

public class Bakery {
    
    // The machine that bakes the cake
    static void bakeCake(String flavor, int layers) {
        System.out.println("Baking a " + layers + "-layer " + flavor + " cake.");
    }

    public static void main(String[] args) {
        // FIX 1: Pass the String first, then the integer!
        bakeCake("Chocolate", 3); 
        
        // FIX 2: Just call the method to print. Don't try to save a value, 
        // because a 'void' method doesn't give you a value back!
        bakeCake("Vanilla", 2); 
    }
}