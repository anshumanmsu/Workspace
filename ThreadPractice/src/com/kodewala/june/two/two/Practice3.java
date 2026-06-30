package com.kodewala.june.two.two;

class Task implements Runnable{
	@Override
	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.println(i+ " Value is printed by : " +Thread.currentThread().getName());
		}
	}
}







public class Practice3 {
	public static void main(String[] args) {
		Task task=new Task();
        Thread t1=new Thread(task);
        
        Thread t2=new Thread(task);
        
        t1.start();
        t2.start();
	}

}
