package com.kodewala.synchroniz;

class Printer {

    synchronized void print() {

        System.out.println(Thread.currentThread().getName() + " got the lock");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i + " printed by " + Thread.currentThread().getName());

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
        }

        System.out.println(Thread.currentThread().getName() + " released the lock");
    }
}

class MyThread extends Thread {

    Printer printer;

    MyThread(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        printer.print();
    }
}

public class BestDemo {

    public static void main(String[] args) {

        Printer p = new Printer();   // Only ONE object

        MyThread t1 = new MyThread(p);
        MyThread t2 = new MyThread(p);

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();
    }
}
