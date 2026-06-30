package com.kodewala.sunday;

class Player {
    String username;
    int health;
    int level;

    // Constructor A (Master)
    Player(String username, int health, int level) {
        this.username = username;
        this.health = health;
        this.level = level;
    }

    // Constructor B (New User)
    Player(String username) {
        this(username, 100, 1);
    }

    // Constructor C (Guest User)
    Player() {
        this("Guest", 100, 1);
    }

    // Method to display player details
    public void playerDetails() {
        System.out.println("Username: " + username);
        System.out.println("Health: " + health);
        System.out.println("Level: " + level);
    }
}

public class SecondExecuter {
    public static void main(String[] args) {

        // Using Master constructor
        Player p1 = new Player("Anshuman", 80, 5);

        // Using New User constructor
        Player p2 = new Player("Rahul");

        // Using Guest constructor
        Player p3 = new Player();

        p1.playerDetails();
        p2.playerDetails();
        p3.playerDetails();
    }
}