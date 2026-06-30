package com.kodewala.threads.runnable;

class MyThread implements Runnable {
    @Override
    public void run() {
        System.out.println("MyThread.run().......attending kodewala classes----STARTED AT 9 AM");
        System.out.println("MyThread.run()");
        System.out.println("MyThread.run()");
        System.out.println("MyThread.run()");
        //T1 (student) can go to sleep/wait/pause state.(30 mins)-->waiting state
        //Once waiting is over,T1 will move to runnable-->CPU gives time to T1-->RUNNING STATE
        System.out.println("MyThread.run()");
        System.out.println("MyThread.run()");
        
        
        System.out.println("MyThread.run()....attending kodewala classes---END at 6PM");
    }//Once run method is completed,your thread T1 is terminated/dead
}

public class Driver1 {
    public static void main(String[] args) {

        MyThread myThread = new MyThread();

        Thread t1 = new Thread(myThread);
        t1.start();
    }
}