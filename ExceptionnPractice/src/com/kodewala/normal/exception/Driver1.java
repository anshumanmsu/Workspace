package com.kodewala.normal.exception;

public class Driver1 {
	public static void main(String args[]) {
		
		
	try {
		String first=args[0];
		int name=Integer.parseInt(first);
		System.out.println("Enter name");
		
	}
	catch(ArrayIndexOutOfBoundsException e) {
		e.printStackTrace();
		System.out.println("Driver1");
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	}}


