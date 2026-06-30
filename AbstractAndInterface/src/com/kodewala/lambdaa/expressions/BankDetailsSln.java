package com.kodewala.lambdaa.expressions;

public class BankDetailsSln {

	public static void main(String[] args) {

		IBank ibank = (int a) -> a * a;

		int totalManagers = ibank.totalBankManagers(20);

		System.out.println(totalManagers);

		ibank.getBankDetails(
				"Union Bank Of India",
				"Super Market",
				50000000000000000L
		);
	}
}