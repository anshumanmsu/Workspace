package com.practice.checkedd1;


class InvalidPasswordException extends Exception {
    InvalidPasswordException(String message) {
        super(message);
    }
}

public class Driver3 {
    
    // 2. The Validation Method (The Security Guard)
    public void checkPasswordLength(String pass) throws InvalidPasswordException {
        if (pass.length() < 4) {
            // Password is too short! Throw the alert outward.
            throw new InvalidPasswordException("Password must be at least 4 characters long. Try Again.");
        } else {
            System.out.println("Password accepted. Account secured!");
        }
    }

    public static void main(String[] args) {
        // We use the default empty constructor
        Driver3 d = new Driver3(); 
        
        // 3. The User Interface (Where we handle the alert)
        try {
            System.out.println("Attempting to use password: 'abc'");
            d.checkPasswordLength("abc"); // This will fail and jump to the catch block
        } catch (InvalidPasswordException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("\n-------------------\n");
        
        try {
            System.out.println("Attempting to use password: 'secure123'");
            d.checkPasswordLength("secure123"); // This will succeed
        } catch (InvalidPasswordException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}