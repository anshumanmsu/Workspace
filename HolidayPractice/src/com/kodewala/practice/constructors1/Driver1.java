package com.kodewala.practice.constructors1;

class GameCharacter {

    String name;
    int health;

    GameCharacter() {
        name = "Unknown NPC";
        health = 100;
    }

    GameCharacter(String name, int health) {
        this.name = name;
        this.health = health;
    }

    void showCharacter() {
        System.out.println("Name : " + name);
        System.out.println("Health : " + health);
    }
}

class Mage extends GameCharacter {

    int magicPower;

    // Noob Mage
    Mage() {
        this("Novice Mage", 80, 50);
    }

    // Custom Mage
    Mage(String name, int health, int magicPower) {
        super(name, health);
        this.magicPower = magicPower;
    }

    void showMage() {
        System.out.println("Name : " + name);
        System.out.println("Health : " + health);
        System.out.println("Magic Power : " + magicPower);
    }
}

public class Driver1 {

    public static void main(String[] args) {

        Mage m1 = new Mage();
        m1.showMage();

        System.out.println();

        Mage m2 = new Mage("Anshuman", 120, 95);
        m2.showMage();
    }
}