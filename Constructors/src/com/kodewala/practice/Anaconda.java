package com.kodewala.practice;


class Snake{
	Snake(int age){
		System.out.println("Age 20");
		
	}
	Snake(String name,int age){
		System.out.println("name: "+ name + ", and age: "+age);
	}
	
	Snake(boolean g){
		this("Anshuman",20);
		System.out.println("Starts from here");
		
	}
}

public class Anaconda {
	public static void main(String[] args) {
		Snake s=new Snake(false);
	}

}
