package com.kodewala.own.user.defined.exception.cw;

class InvalidAgeException extends Exception {

	InvalidAgeException(String message) {

		super(message);
	}
}

public class Driver {

	public static void main(String[] args) {

		int age = 15;

		try {

			if (age < 18) {

				throw new InvalidAgeException(
						"Age must be greater than or equal to 18");
			}

			System.out.println("Eligible");

		}

		catch (InvalidAgeException e) {

			e.printStackTrace();
		}
	}
}