package com.kodewala.exception.handling;

public class Driver {
	public static void main(String[] args) {
		String name = null;
		try {

			System.out.println(name.length());
			System.out.println("After length");
		} catch (Exception e) {
			name = "NA";
			e.printStackTrace();

		}
		for (int i = 0; i <= 5; i++) {
			System.out.println("Driver.main()" + i);// ctrl+shift+f to make code in order

		}

	}

}
