package com.kodewala.hashset;

import java.util.HashSet;
import java.util.Set;

class Person{
	
}

public class Driver1 {
	public static void main(String args[]) {
		Person p1=new Person();
		Person p2=new Person();
		
		System.out.println(p1.hashCode());//366712642
		
		System.out.println(p2.hashCode());//1829164700 unique has code as object is created using new keyword
		
		String s1="Anshuman";
		String s2="Anshuman";
		
		System.out.println(s1.hashCode());//-448296153
		System.out.println(s2.hashCode());//-448296153 same hashcode as no new object is created..
		
		
		
	}

}
