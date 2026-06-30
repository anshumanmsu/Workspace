package com.kodewala.practice.constructors;

class Practice
{
private int marks;
private String name;
public int getMarks() {
	return marks;
}
public void setMarks(int marks) {
	this.marks = marks;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}



}


public class JustEncapsulation {
	public static void main(String[] args) {
		Practice p=new Practice();
		
		p.setMarks(80);
		p.setName("Anshu");
		
		System.out.println(p.getMarks());
		System.out.println(p.getName());
	}
	

}
