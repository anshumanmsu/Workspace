package com.kodewala.sleep.join;

class Cookingg extends Thread{
	@Override
	public void run() {
		System.out.println("Food is being prepared...");
		
		try {
			sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Food prep Done.....");
		
	}
}

public class NotInOrder {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("Waiter took the order...");
		
		Cookingg t1=new Cookingg();
		t1.start();//cooking started......
		
		t1.join();
		
		System.out.println("Food is being served.......");
		
		
	}

}
