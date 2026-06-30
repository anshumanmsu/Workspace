package com.kodewala.june.two.two;


class DecreasingNumber implements Runnable {
    @Override
    public void run() {
        
        for (int i = 10; i >= 1; i--) {
            try {
                
                Thread.sleep(1000); 
                System.out.println(i);
            } catch (InterruptedException e) {
                System.out.println("Countdown interrupted!");
            }
        }
    }
}
public class Practice5{
	public static void main(String[] args) {
		DecreasingNumber dn=new DecreasingNumber();
		Thread t1=new Thread(dn);
		t1.start();
	}
}
