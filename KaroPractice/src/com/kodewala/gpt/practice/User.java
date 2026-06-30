package com.kodewala.gpt.practice;

public class User
{
	String username;
	User(String username)
	{
		this.username=username;
		System.out.println("user created "+username);
	}
	
	public static void main(String[] args) {
		User u1=new User("Anshuman");
	}
}
