package com.kodewala.sunday;

class SmartPhone {
    String brand;
    int batteryLevel;

    // Constructor WITHOUT using this (wrong way intentionally)
    SmartPhone(String brand, int batteryLevel) {
        this.brand = brand;
        this.batteryLevel = batteryLevel;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Battery: " + batteryLevel);
    }
}

public class FirstExecuter {
    public static void main(String[] args) {
        SmartPhone smartphone = new SmartPhone("Samsung", 80);
        smartphone.display();
    }
}