package com.anshuman.debug;

public class MultipleMainMethodInClass {
	
	int a=10;
	public static void main(int a) {
		System.out.println("hiiii");
		int b=10;
		int sum=a+b;
		System.out.println(sum);
		
	}
	public static void main(String[] args) {
		MultipleMainMethodInClass.main(10);
		
	}

}
