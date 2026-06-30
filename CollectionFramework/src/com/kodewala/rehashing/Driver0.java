package com.kodewala.rehashing;

import java.util.HashSet;
import java.util.Set;

class Employee{
	String name;
	Employee(String name){
		super();
		this.name=name;		
	}
	@Override
	public boolean equals(Object obj) {
		Employee e=(Employee) obj;
		return this.name.equals(e.name);
	}
	@Override
	public int hashCode() {
		return this.name.hashCode();
	}
}


public class Driver0 {
	public static void main(String[] args) {
		Set<String> cities=new HashSet<>();
		cities.add("kolkata");
		cities.add("sultanpur");
		cities.add("jaunpur");
		cities.add("sultanpur");
		
		System.out.println(cities.size());//3 is size
		
		Set<Employee> emps=new HashSet<>();
		Employee e1=new Employee("ritesh");
		Employee e2=new Employee("anshuman");
		Employee e3=new Employee("durga");
		Employee e4=new Employee("ritesh");
		
		emps.add(e1);
		emps.add(e2);
		emps.add(e3);
		emps.add(e4);
		System.out.println(emps.size());
		
		
		
		
	}


}
