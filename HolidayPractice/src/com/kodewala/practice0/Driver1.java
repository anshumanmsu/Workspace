package com.kodewala.practice0;

class CheckPass{
	public void isValidPassword(String pwd) {
		if(pwd.length()>8 && !pwd.equals("password")) {
			System.out.println("You are eligible");
		}
		else {
			System.out.println("You are not eligible");
		}
	}
}


public class Driver1 {
	public static void main(String[] args) {
		CheckPass c=new CheckPass();
		
		c.isValidPassword("anshu@1234444");
	}

}
