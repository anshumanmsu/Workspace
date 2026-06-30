package com.kodewala.lambdaa.expressions;

public interface IBank {

	int totalBankManagers(int a);

	default void getBankDetails(String name, String address, long bankValuation) {

		System.out.println(name);
		System.out.println(address);
		System.out.println(bankValuation);
	}
}