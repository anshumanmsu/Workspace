package com.kodewala.synchroniz;

class BankAccounts {

    private static int balance = 1000;

    public static void withdraw(int amount) {

        System.out.println(Thread.currentThread().getName()
                + " some other logic.....50 lines");

        synchronized (BankAccountt.class) {

            if (balance >= amount) {

                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                balance = balance - amount;

                System.out.println(Thread.currentThread().getName()
                        + " completed withdrawal. Balance = " + balance);

            } else {

                System.out.println(Thread.currentThread().getName()
                        + " Insufficient Balance");
            }
        }
    }

    public int getBalance() {
        return balance;
    }
}

class Customers extends Thread {

    public Customers(String name) {
        super(name);
    }

    @Override
    public void run() {
        BankAccounts.withdraw(800);
    }
}

public class StaticSynchronizationDemo {

    public static void main(String[] args) throws Exception {

        BankAccountt account = new BankAccountt();

        System.out.println("Initial Balance = " + account.getBalance());

        Customers t1 = new Customers("Anshuman is doing PhonePe");
        Customers t2 = new Customers("Anshuman's sis is doing GPay");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance = " + account.getBalance());
    }
}