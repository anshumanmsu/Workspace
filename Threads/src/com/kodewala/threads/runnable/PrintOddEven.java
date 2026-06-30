package com.kodewala.threads.runnable;

class OddNumbers implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i < 20; i += 2) {

            if (i == 9) {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            System.out.println("Odd : " + i + " Printed by " +
                    Thread.currentThread().getName());
        }
    }
}

class EvenNumbers implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 20; i += 2) {

            if (i == 10) {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            System.out.println("Even : " + i + " Printed by " +
                    Thread.currentThread().getName());
        }
    }
}

public class PrintOddEven {
    public static void main(String[] args) {

   OddNumbers oddNumbers=new OddNumbers();
   Thread t1=new Thread(oddNumbers);
   
   EvenNumbers evenNumbers=new EvenNumbers();
   Thread t2=new Thread(evenNumbers);

        t1.start();
        t2.start();
    }
}