package com.kodewala.practice0;

import java.util.Arrays;

class TakesInte {

	String[] takeInput(int roleId) {

		switch (roleId) {

		case 1:
			return new String[] { "READ", "WRITE", "DELETE" };

		case 2:
			return new String[] { "READ", "WRITE" };

		case 3:
			return new String[] { "READ" };

		default:
			return new String[] { "NO ACCESS" };
		}
	}
}

public class Driver3 {

	public static void main(String[] args) {

		TakesInte t = new TakesInte();

		String[] permissions = t.takeInput(1);

		System.out.println(Arrays.toString(permissions));
	}
}