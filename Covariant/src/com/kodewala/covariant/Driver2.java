package com.kodewala.covariant;

class Alok{
	 Alok getSalary() {
		 System.out.println("24 lpa");
		 return this;
	 }
}
class Anshuman extends Alok{
	@Override
	Anshuman getSalary() {
		System.out.println("25 lpa");
		return this;
	}
}

public class Driver2 {
	public static void main(String[] args) {
		Anshuman a=new Anshuman();
		a.getSalary();
	}

}
