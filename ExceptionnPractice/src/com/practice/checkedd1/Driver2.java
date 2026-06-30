package com.practice.checkedd1;

// This is our custom "Red Alert" button
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Driver2 {
    
    // We simulate a bank account with variables
    int balance = 300; 

    public void withdraw(int amount) throws InsufficientBalanceException {
        System.out.println("Attempting to withdraw:" + amount);
        
        if (amount > balance) {
            // Something went wrong! Trigger the alert.
            throw new InsufficientBalanceException("Transaction Failed: You only have " + balance);
        } else {
            // Everything is fine.
            balance -= amount;
            System.out.println("Success! Remaining balance: " + balance);
        }
    }

    public static void main(String[] args) {
        Driver2 atm = new Driver2();
        try {
            atm.withdraw(500); // This will trigger the exception
        } catch (InsufficientBalanceException e) {
            // This is where we "catch" the alert and decide what to show the user
            System.out.println("Error: " + e.getMessage());
        }
    }
}