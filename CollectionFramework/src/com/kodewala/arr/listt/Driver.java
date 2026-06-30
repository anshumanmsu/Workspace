package com.kodewala.arr.listt;

import java.util.ArrayList;


public class Driver {
	public static void main(String[] args) {
		
		ArrayList<String> studentList = new ArrayList<String>(); // default capacity is 10
		
		studentList.add("Anshuman"); // Index 0
		studentList.add("Alok");     // Index 1
		studentList.add("Priyam");   // Index 2
		studentList.add("Piyush");   // Index 3
		studentList.add("Harshvardhan"); // Index 4
		studentList.add("Anshuman"); // Index 5
		studentList.add("Alok");
		studentList.add("Priyam");
		studentList.add("Piyush");
		studentList.add("Harshvardhan");
		
		
		//System.out.println(studentList.get(5)); 
		
		for(int i = 0; i < studentList.size(); i++) {
			String currentElement = studentList.get(i);
			
          
			if(currentElement.toUpperCase().startsWith("A")) { 
				System.out.println(currentElement);
			}
		}
	}
}