package com.kodewala.sunday.may10;

public class Driver1 {
	public static void main(String args[]) {
		String first=args[0];
		int input=Integer.parseInt(first);
		
		int minAge=18;
		int maxAge=65;
		
		if(input>=18 && input<=65) {
			System.out.println("make aadhar");
		}
		else {
			System.out.println("Dont make");
		}
	
	}

}
