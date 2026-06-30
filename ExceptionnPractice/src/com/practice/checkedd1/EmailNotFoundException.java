package com.practice.checkedd1;

public class EmailNotFoundException extends Exception {
	EmailNotFoundException(String message){
		super(message);
		System.out.println("EmailNotFoundException.EmailNotFoundException()");
	}

}
