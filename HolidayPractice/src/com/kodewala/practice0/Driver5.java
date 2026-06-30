package com.kodewala.practice0;

public class Driver5 {

	public static void main(String[] args) {

		String user = null;

		String status = (user != null) ? user : "GUEST";

		System.out.println(status);
	}
}