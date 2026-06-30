package com.kodewala.constructors;
class Delivery {

    String customerName;
    double itemValue;
    String deliveryDate;
    String status;

    // Default Constructor
    Delivery() {
        customerName = "Not Assigned";
        itemValue = 0.0;
        deliveryDate = "Not Scheduled";
        status = "Pending";
    }

    // Method to display details
    void display() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Item Value: " + itemValue);
        System.out.println("Delivery Date: " + deliveryDate);
        System.out.println("Status: " + status);
        System.out.println("---------------------------");
    }
}

public class MainApp {
    public static void main(String[] args) {

        // Creating 3 objects
        Delivery d1 = new Delivery();
        Delivery d2 = new Delivery();
        Delivery d3 = new Delivery();

        // Printing default values
        System.out.println("Default Values:");
        d1.display();
        d2.display();
        d3.display();

        // Assigning different values
        d1.customerName = "Anshuman";
        d1.itemValue = 500;
        d1.deliveryDate = "02-Apr-2026";
        d1.status = "Shipped";

        d2.customerName = "Rahul";
        d2.itemValue = 1200;
        d2.deliveryDate = "03-Apr-2026";
        d2.status = "Delivered";

        d3.customerName = "Priya";
        d3.itemValue = 800;
        d3.deliveryDate = "04-Apr-2026";
        d3.status = "Out for Delivery";

        // Printing updated values
        System.out.println("Updated Values:");
        d1.display();
        d2.display();
        d3.display();
    }
}
