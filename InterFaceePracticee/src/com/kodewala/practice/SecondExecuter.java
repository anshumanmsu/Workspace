package com.kodewala.practice;

interface BankRules {
	void clearSign();
	void linkToAadhar();
	
	default int multiplyNumbers (int a,int b) {
		System.out.println("multiply");
		return a*b ;
	}
	
	default int addNumbers(int a,int b ) {
		System.out.println("add");
		return a+b;
	}
	default void justFun()
	{
		System.out.println("BankRules.justFun()");
	}
	default void sultan()
	{
		System.out.println("BankRules.sultanlpa24()");
		realToConnectToServer();
	}
	void realConnectToServer();
	static void minBalance(){
		System.out.println("Minimum Balance is 1000");
		gettoserver(); 
	}

	// You need to add this definition!
	private static void gettoserver() {
		System.out.println("Connecting to the bank server...");
	}
	private void realToConnectToServer()
	{
		System.out.println("BankRules.sultan()");
	}
	
}

class JustRules implements BankRules {

	@Override
	public void clearSign() {
		System.out.println("BankRules.JustRules.clearSign()");
	}

	@Override
	public void linkToAadhar() {
		System.out.println("BankRules.JustRules.linkToAadhar()");
		BankRules.minBalance();
	}

	@Override
	public void realConnectToServer() {
		// TODO Auto-generated method stub
		
	}
}

public class SecondExecuter {
	public static void main(String[] args) {
		JustRules obj = new JustRules();
		
		// 1. Calling the regular abstract methods you overrode
		obj.clearSign();
		obj.linkToAadhar();
		
		int product = obj.multiplyNumbers(5, 4);
		System.out.println("Result of multiplying: " + product);
		
		// 2. Calling DEFAULT methods (use the object and pass the numbers!)
		int sum = obj.addNumbers(30, 26);
		System.out.println("Result of adding: " + sum);
		
		obj.justFun();
		
	}
}