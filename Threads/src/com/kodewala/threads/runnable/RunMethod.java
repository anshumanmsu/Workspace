package com.kodewala.threads.runnable;



class Numbers extends Thread {
    @Override
    public void run() {
    	//Running
        System.out.println("Numbers.run()");

        for (int i = 0; i <= 10; i++) {
            System.out.println("Number is " + i +" and printed by "+Thread.currentThread().getName());

            if (i == 5) {
                System.out.println("Sending " + Thread.currentThread().getName() + " to sleep state");

                try {
                    Thread.currentThread().sleep(5000); // sleep for 5 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Sleep time over... start executing again");
            }
        }
    }//TERMINATED
}

public class RunMethod {
	public static void main(String[] args) {
	Numbers numbers=new Numbers();
		numbers.run();//RUNNABlE
	}

}
