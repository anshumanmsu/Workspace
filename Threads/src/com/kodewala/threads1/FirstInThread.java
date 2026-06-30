package com.kodewala.threads1;

public class FirstInThread {
	public static void main(String[] args) {
		System.out.println("Who is executing this code ?? "+Thread.currentThread().getName());//main thread is executing
		
		Thread.currentThread().setName("My Thread");//we can change name also
		System.out.println("who is executing again "+Thread.currentThread().getName());
		
		
		FirstInThread f=new FirstInThread();//creating object
		
		f.someMethod();
	}
	
	public void someMethod() {
		System.out.println("Who is executing somemethod "+Thread.currentThread().getName());
		System.out.println("Helloworld.someMethod ");
	}

}
