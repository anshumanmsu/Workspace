package com.kodewala.practice1;

public class Practice2 {
	public static void main(String[] args) {
		System.out.println("This is executed by main :"+Thread.currentThread().getName());
		
		CreatingThread ct=new CreatingThread();
		ct.setName("T1");
		ct.start();//new thread started main+t1
		
		CreatingThread ct1=new CreatingThread();
		ct1.setName("T2");
		ct1.start();
		
	}

}
class CreatingThread extends Thread{
	public void run() {
		System.out.println("My own thread :"+Thread.currentThread().getName());
		
		
	}
}
class Pay{
	void doPay() {
		System.out.println("Pay.doPay()"+Thread.currentThread().getName());
	}
}