package com.kodewala.methodplaying;


class Bank {

    public void getDeposit(String args[]) {
        String name = args[0];
        double balance = Double.parseDouble(args[1]);

        System.out.println("Name and Balance is " + name + " " + balance);
    }
}

public class JustPlaying {

    public static void main(String[] args) {

     

        Bank b = new Bank();
        b.getDeposit(args);
    }
}

/*
 * package com.kodewala.methodplaying;
 * 
 * 
 * class Bank {
 * 
 * public void getDeposit(String name, double balance) {
 * System.out.println("Name and Balance is " + name + " " + balance); } }
 * 
 * public class JustPlaying {
 * 
 * public static void main(String[] args) {
 * 
 * String name = args[0]; double balance = Double.parseDouble(args[1]);
 * 
 * Bank b = new Bank(); b.getDeposit(name, balance); } }
 * 

 */