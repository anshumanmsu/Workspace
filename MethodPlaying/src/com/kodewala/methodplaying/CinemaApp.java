package com.kodewala.methodplaying;

public class CinemaApp {
    
    public static void printTicketReceipt(String name, int number) {
        int totalTicket = number * 10;
        
        System.out.println("Movie Name: " + name );
        System.out.println("Number of Tickets: " + number);
        System.out.println("Total Cost: " + totalTicket);
    }

    public static void main(String[] args) {

        CinemaApp.printTicketReceipt("PK", 3);
        CinemaApp.printTicketReceipt("PanSinghTomar", 5);
    }
}