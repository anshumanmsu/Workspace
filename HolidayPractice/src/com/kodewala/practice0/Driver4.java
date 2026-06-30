package com.kodewala.practice0;

class Program4 {

	double processWithdrawl(double balance, double amount) {

		if (amount <= balance) {

			return balance - amount;

		} else {

			return -1;

		}
	}
}

public class Driver4 {

	public static void main(String[] args) {

		Program4 pr = new Program4();

		double result = pr.processWithdrawl(200.4, 199.4);

		System.out.println(result);
	}
}