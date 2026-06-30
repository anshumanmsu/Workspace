package com.kodewala.constructors;

public class ConstructorOverloading {
	int rollNo;
	int date;
	String name;
	String schoolName;
	String studentId;

	ConstructorOverloading(int rollNo, int date) {
		this.rollNo = rollNo;
		this.date = date;
	}

	ConstructorOverloading(String name, String schoolName) {
		this.name = name;
		this.schoolName = schoolName;
	}

	ConstructorOverloading(String studentId) {
		this.studentId = studentId;
	}
}

class Explore {
	public static void main(String[] args) {
		
		ConstructorOverloading obj1 = new ConstructorOverloading(22, 18);
		ConstructorOverloading obj2 = new ConstructorOverloading("Anshuman", "St. Xavier");
		ConstructorOverloading obj3 = new ConstructorOverloading("ABC123");

		System.out.println(obj1.rollNo + " " + obj1.date);
		System.out.println(obj2.name + " " + obj2.schoolName);
		System.out.println(obj3.studentId);
	}

		
	}


