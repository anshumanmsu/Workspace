
package com.kodewala.normal.exception;

import java.util.Scanner;

public class JustPractice {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in);) {

			System.out.println("Enter Number");
			int number = sc.nextInt();

			int result = 0;
			int resultAgain = 0;
			try {

				result = number / 0;

			} catch (ArithmeticException e) {

				e.printStackTrace();

			}
			System.out.println("Anshuman" + number);

			number += 1;
			try {

				resultAgain = number / 2;

			} catch (Exception e) {
				e.printStackTrace();

			}
			System.out.println("Im here");
			System.out.println(resultAgain);

		}
	}
}