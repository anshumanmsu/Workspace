package com.kodewala.inface.gpt.practice;

interface Payment
{
	public abstract void makePayment();
}
class PhonePe implements Payment
{
	public void makePayment()
	{
		System.out.println("PhonePe.makePayment()");
	}
 	
}


public class secondexecuter {
	public static void main(String[] args) {
		Payment payment =new PhonePe();
		payment.makePayment();
	}
	
	

}
