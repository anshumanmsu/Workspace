package com.kodewala.threads1;

class MyThreads extends Thread{
	@Override
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("MyThreads.run() " + i + Thread.currentThread().getName());
			
		}
	}
	
}

public class PrintNumber {
	public static void main(String[] args) {
		
		MyThreads t0 =new MyThreads();
		t0.start();
		
		
		MyThreads t1 =new MyThreads();
		t1.start();
	}
	

	

}
