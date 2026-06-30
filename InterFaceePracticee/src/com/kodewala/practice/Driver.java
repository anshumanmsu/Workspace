package com.kodewala.practice;

interface MobileUtil {
	void mobileDisplay();
	
	static void checkBattery() {
		System.out.println("Battery OK");
	}
}

class Mobile implements MobileUtil {
	public void mobileDisplay() {
		System.out.println("Mobile.mobileDisplay()");
		MobileUtil.checkBattery();
	}
}

public class Driver {
	public static void main(String[] args) {
		Mobile mobile = new Mobile();
		mobile.mobileDisplay();
	}
}