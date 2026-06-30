package com.kodewala.hashcode.focus;

import java.util.HashSet;
import java.util.Set;

class Student extends Object{
	String name;
	Student(String name){
		super();
		this.name=name;
		}
	@Override
	public boolean equals(Object obj) {
		Student s=(Student)obj;
		return this.name.equals(s.name);
	}

//	@Override
//	public int hashCode() {
//		return this.name.hashCode();
//	}
}

public class Driver3 {
	public static void main(String[] args) {
		Student s1=new Student("anshuman");
		Student s2=new Student("durga");
		Student s3=new Student("ritesh");
		Student s4=new Student("ankit");
		Student s5=new Student("anshuman");
		Student s6=new Student("ankit");
		
		Set<Student> names=new HashSet<>();
		names.add(s1);
		names.add(s2);
		names.add(s3);
		names.add(s4);
		names.add(s5);
		names.add(s6);
		
		
		
		
	}

}
