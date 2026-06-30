package com.kodewala.covariant;

class Payment {
    public Payment setAmount(double amt) {
        System.out.println("Amount set to: " + amt);
        return this; // Returns the exact same Payment object you are working with
    }
    public Payment setUPI(String upiId) {
        System.out.println("UPI set to: " + upiId);
        return this;
    }
}

// Inside your main method, you can do this cool trick:
// Payment p = new Payment().setAmount(500).setUPI("anshuman@ybl");


public class Driver3 {
	public static void main(String[] args) {
		 Payment p = new Payment();
		 p.setAmount(500);
		 p.setUPI("Anshuman@upi");
	
		
	}

}
