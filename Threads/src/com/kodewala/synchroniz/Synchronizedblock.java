package com.kodewala.synchroniz;

class BankAccountt {
    private int balance = 1000;

    public  void withdraw(int amount) {

        System.out.println(Thread.currentThread().getName()
                + " some other logic.....50 lines");//slow down the performance.....

        synchronized (this)//only one thread will be able to execute this
        {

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

class Customerr extends Thread {

    private BankAccountt account;

    public Customerr(BankAccountt account, String name) {
        super(name);
        this.account = account;
    }

    @Override
    public void run() {
        account.withdraw(800);
    }
}

public class Synchronizedblock {

    public static void main(String[] args) throws Exception {

        BankAccount account = new BankAccount();

        System.out.println("Initial Balance = " + account.getBalance());

        Customer t1 = new Customer(account, "Anshuman is doing PhonePe");
        Customer t2 = new Customer(account, "Anshuman's sis is doing GPay");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance = " + account.getBalance());
    }
}