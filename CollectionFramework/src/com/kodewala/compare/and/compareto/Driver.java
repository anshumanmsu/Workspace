package com.kodewala.compare.and.compareto;

import java.util.TreeSet;

class Employee10 implements Comparable<Employee10>{
	int salary;
    String name;
    public Employee10(int _salary,String _name) {
    	super();
    	this.salary=_salary;
    	this.name=_name;
    }
    @Override
    public int compareTo(Employee10 e2) {
    	return (this.salary -e2.salary);
    }
	
	
}

public class Driver {
	public static void main(String[] args) {
		Employee10 e1=new Employee10(12000,"rohit");
		Employee10 e2=new Employee10(9000,"shubham");
		
		//are these comparable.
		TreeSet<Employee10> ts=new TreeSet<>();
		ts.add(e1);
		ts.add(e2);
		
		System.out.println(ts);
		
		for(Employee10 e: ts) {
			System.out.println(e.name + " " +e.salary);
		}
		
		
	}

}
