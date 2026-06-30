package com.kodewala.polymorphism;

class Delivery {
    // Parent method
    public void doDelivery() {
        System.out.println("Standard Delivery: Bringing the package to the door.");
    }
}

class EcomDelivery extends Delivery {
    
    // We use the EXACT same name to override the parent's method
    @Override
    public void doDelivery() {
        System.out.println("E-Commerce Delivery: Bringing the package and scanning the barcode!");
    }
}

public class Driver {
    public static void main(String[] args) {
        
        // The remote is "Delivery", but the TV is "EcomDelivery"
        Delivery delivery = new EcomDelivery(); 
        
        // Because the button "doDelivery" exists on the remote, it works!
        // And because the TV is an EcomDelivery TV, it will use the EcomDelivery version.
        delivery.doDelivery(); 
    }
}