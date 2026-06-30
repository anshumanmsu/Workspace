package com.kodewala.threads.runnable;

class PrintNumbers extends Thread {
    @Override
    public void run() {
        System.out.println("PrintNumbers.run()");

        for (int i = 0; i <= 10; i++) {
            System.out.println("Number is " + i +" and printed by "+Thread.currentThread().getName());

            if (i == 5) {
                System.out.println("Sending " + Thread.currentThread().getName() + " to sleep state");

                try {
                    Thread.sleep(5000); // sleep for 5 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Sleep time over... start executing again");
            }
        }
    }
}
public class Driver2 {

    public static void main(String[] args) {

        System.out.println("Main thread started");

        PrintNumbers p1 = new PrintNumbers();
        p1.start();
       

        System.out.println("Main thread ended");
    }
}