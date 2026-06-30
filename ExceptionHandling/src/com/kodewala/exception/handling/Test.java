package com.kodewala.exception.handling;

public class Test {
	static int number;
	
	public static void main(String[] args) {
		System.out.println("Exception start");
		
		try {
			System.out.println("start");
			System.out.println(number/0);
		}
		catch(ArithmeticException e) {
			{
				e.printStackTrace();
				System.out.println(e.getMessage());
			}
			System.out.println("sample");
		}
	
		
	}

}
