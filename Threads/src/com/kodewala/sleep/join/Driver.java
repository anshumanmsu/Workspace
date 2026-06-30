package com.kodewala.sleep.join;

class Cooking extends Thread{
	@Override
	public void run() {
		System.out.println(" Food is being prepared...["+Thread.currentThread().getName()+"]");
		try {
			sleep(5000);
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Food preparation done...["+Thread.currentThread().getName()+"]");
		
	}
}

public class Driver {
	public static void main(String[] args) throws InterruptedException {
		Thread.currentThread().setName("Waiter");
		System.out.println(" Waiter took the order...["+Thread.currentThread().getName()+"]");
		
		Cooking t1=new Cooking();
		t1.setName("Cook");
		t1.start();//cooking started
		
		t1.join();
		
		System.out.println("Waiter started serving food...["+Thread.currentThread().getName()+"]");
	}

}
