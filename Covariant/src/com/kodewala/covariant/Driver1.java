package com.kodewala.covariant;

class Bank {
    // Parent method returns a Bank object
    public Bank getPrint() {
        System.out.println("Bank");
        return new Bank();
    }
}

// Sahukar is now a separate class that extends Bank
class Sahukar extends Bank {
    
    @Override
    // COVARIANCE: The return type is Sahukar, which is a child of Bank!
    public Sahukar getPrint() {
        System.out.println("Sahukar");
        return new Sahukar();
    }
}

public class Driver1 {
    public static void main(String[] args) {
        Sahukar s = new Sahukar();
        
        // This will now successfully call the overridden method
        // and return a Sahukar object.
        s.getPrint(); 
    }
}