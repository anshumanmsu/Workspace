package com.kodewala.june.two.two;

class Print extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i > 10) {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    System.out.println("Thread was interrupted!");
                }
            }
            // Move this OUTSIDE the catch block!
            System.out.println(i + " is printed by " + Thread.currentThread().getName());
        }
    }
}
public class Practice4 {
	public static void main(String[] args) {
		Print p=new Print();
	    p.start();
	}
	

}
