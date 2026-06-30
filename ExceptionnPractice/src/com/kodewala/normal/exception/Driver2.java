package com.kodewala.normal.exception;

public class Driver2 {
	public static void main(String[] args) {
		try {
			String name=null;
			
			System.out.println(name.length());
			
			System.out.println("Kodewala");
			
			int num=5;
			int result=num/0;
			System.out.println(result);
			System.out.println("Driver2.main()");
		}
		catch(NullPointerException|ArithmeticException e) {
			e.printStackTrace();
			
		}
	}

}
