package com.kodewala.practice1;

public class Practice1 {
	public static void main(String[] args) {
		System.out.println("Start Printing");
		System.out.println("Which thread is executing this one :"+Thread.currentThread().getName());
		
		Thread.currentThread().setName("My thread");
		System.out.println("Who is doing it again :"+Thread.currentThread().getName());
		
		FirstInPractice fip=new FirstInPractice();
		fip.getItPrinted("Executing it");
		
	}

}
class FirstInPractice{
	String getItPrinted(String name) {
		System.out.println("Who is executing other method :"+Thread.currentThread().getName());
		return "anshuman";
	}
}

