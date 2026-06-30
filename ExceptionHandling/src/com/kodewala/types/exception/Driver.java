package com.kodewala.types.exception;

public class Driver {
    public static void main(String[] args) {
        
        // ---------------------------------------------------------
        // 1. UNCHECKED / RUNTIME EXCEPTION
        // ---------------------------------------------------------
        String name = null; // Changed from "" to null to trigger the exception
        
        try {
            // Trying to get the length of 'null' will crash the program 
            // if we don't catch it!
            System.out.println(name.length()); 
        } catch (NullPointerException e) {
            System.out.println("Unchecked Exception caught: You tried to measure something that doesn't exist!");
        }
        
        // ---------------------------------------------------------
        // 2. CHECKED EXCEPTION
        // ---------------------------------------------------------
        try {
            // Capital 'C' for Class, and quotes around the class name
            Class.forName("com.kodewala.types.exception.Driver");
            System.out.println("Class loaded successfully!");
            
            // Other examples of checked exceptions happen when you try to:
            // - Read a file that might not be there (FileNotFoundException)
            // - Connect to a database that might be down (SQLException)
            
        } catch (ClassNotFoundException e) { // Fixed typo here
            System.out.println("Checked Exception caught: Could not find the specified class.");
        }
                
    }
}