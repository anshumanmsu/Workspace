package com.kodewala.inheritance.overriding;

class Banking {
	public int a;

	public Banking(int a) {
		this.a = a;
	}

	void bankDocuments(int aadharNumber, String holderName, String holderAdd) {
		System.out.println("Required Things for opening account " + a);
	}

}

class PanCard extends Banking {

	public PanCard() {
		super(5);
	}

	@Override
	public void bankDocuments(int aadharNumber, String holderName, String panNumber) {
		System.out.println("PAN Card number is required instead of address...."+a);
	}

}

public class CheckingRules {
	public static void main(String[] args) {
		PanCard pancard = new PanCard();
		pancard.bankDocuments(2701, "Anshuman", "BARBOMUNSHI");
	}

}
