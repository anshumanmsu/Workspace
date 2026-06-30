package com.kodewala.secondday;

interface IBanking {
    void pay();
    void settle();
    void cancelTxn();

    // Default method
    default void printPassbook() {
        System.out.println("IBanking.printPassbook()");
    }
}

class HDFC implements IBanking {

    public void pay() {
        System.out.println("HDFC.pay()");
    }

    public void settle() {
        System.out.println("HDFC.settle()");
    }

    public void cancelTxn() {
        System.out.println("HDFC.cancelTxn()");
    }
}

class GraminBank implements IBanking {

    public void pay() {
        System.out.println("GraminBank.pay()");
    }

    public void settle() {
        System.out.println("GraminBank.settle()");
    }

    public void cancelTxn() {
        System.out.println("GraminBank.cancelTxn()");
    }

    // No override → will use default method from interface
}

public class Driver {
    public static void main(String[] args) {

        IBanking ibanking = new GraminBank();

        ibanking.pay();
        ibanking.printPassbook(); // calling default method
    }
}