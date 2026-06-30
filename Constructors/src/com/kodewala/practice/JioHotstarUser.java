package com.kodewala.practice;

class JioHotstarUser {

    static int totalUsers = 0;
    String name;

  
    {
        totalUsers++;
        System.out.println("New user joined JioHotstar");
        System.out.println("Total Users = " + totalUsers);
    }

  
    JioHotstarUser(String name) {
        this.name = name;
        System.out.println(name + " account created");
        System.out.println();
    }

    public static void main(String[] args) {

        new JioHotstarUser("Anshuman");
        new JioHotstarUser("Rahul");
        new JioHotstarUser("Priya");
    }
}
