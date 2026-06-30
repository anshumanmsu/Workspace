package com.kodewala.inface.gpt.practice;

interface Bank{
	public abstract void pay();
	public abstract void checkBalance();
}
class SBI implements Bank
{
	public void pay()
	{
		System.out.println("SBI.pay()");
	}
	public void checkBalance()
	{
		System.out.println("SBI.checkBalance()");
	}
}

public class firstexecuter {
	public static void main(String[] args) {
		Bank bank =new SBI();
		bank.checkBalance();
		bank.pay();
	}

}
