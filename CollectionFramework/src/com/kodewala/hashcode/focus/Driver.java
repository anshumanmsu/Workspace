package com.kodewala.hashcode.focus;

class Person extends Object{
	private String name;
	
	public Person(String name) {
		super();
		this.name=name;
		
	}
	
	@Override
	public int hashCode(){
		return 4666689;
	}
}


public class Driver {
	public static void main(String[] args) {
		
		String s1="kodewala";
		String s2="kodewala";
		
		System.out.println(s1.hashCode() + " and " + s2.hashCode());
		
		
		Person p1=new Person("Alok");
		Person p2=new Person("Alok");
		
		System.out.println(p1.hashCode() + " and " + p2.hashCode() +" is p1 and p2 equal? " +p1.equals(p2));
	}

}
