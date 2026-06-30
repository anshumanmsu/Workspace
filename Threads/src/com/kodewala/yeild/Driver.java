package com.kodewala.yeild;

class FirstThread extends Thread{
	@Override
	public void run() {
		boolean status=sendEmail();
	}
	public boolean sendEmail() {
		return true;
	}
}
class SecondThread extends Thread{
	@Override
	public void run() {
		System.out.println("SecondThread.run()"+Thread.currentThread().getName());
	}
}

public class Driver {
	public static void main(String[] args) {
		FirstThread t1=new FirstThread();
		t1.start();
		
		SecondThread t2=new SecondThread();
		t2.start();
	}

}
