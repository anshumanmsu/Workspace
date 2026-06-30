package com.kodewala.practice.cloaning;

public class Car implements Cloneable{
	String model;
	
	Car(String model){
		this.model=model;
	}
	@Override
	public Car clone() throws CloneNotSupportedException{
		return (Car) super.clone();
	}
	public static void main(String[] args) throws CloneNotSupportedException {
		
		Car c=new Car("Suzuki");
		
		Car c1=c.clone();
		System.out.println(c.model);
		System.out.println(c1.model);
		
	}
	
}