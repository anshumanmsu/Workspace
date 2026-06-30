package com.kodewala.practice0;

class Discount {

	void calculateTotal(double cartValue, boolean isPremiumMember) {

		double finalAmount;

		// Apply discount
		if (isPremiumMember) {

			double discount = cartValue * 0.10; // 10% discount
			double discountedPrice = cartValue - discount;

			// Add 5% tax
			finalAmount = discountedPrice + (discountedPrice * 0.05);

			System.out.println("Premium Member");
			System.out.println("Final Amount: " + finalAmount);

		} else {

			// No discount, only tax
			finalAmount = cartValue + (cartValue * 0.05);

			System.out.println("Not a Premium Member");
			System.out.println("Final Amount: " + finalAmount);
		}
	}
}

public class Driver2 {

	public static void main(String[] args) {

		Discount d = new Discount();

		d.calculateTotal(1000, true);

	}
}