package com.anshuman.debug;

public class DebugAgain {
	
	    public static void main(String[] args) {

	        int a = 10;
	        int b = 5;

	        int result = divide(a, b);   // 👉 Put breakpoint here

	        System.out.println("Result: " + result);
	    }

	    public static int divide(int x, int y) {

	        int output = 0;

	        output = x / y;   // 👉 Put breakpoint here

	        return output;
	    }
	}

