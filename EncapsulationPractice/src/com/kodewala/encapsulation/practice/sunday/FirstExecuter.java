package com.kodewala.encapsulation.practice.sunday;


	class Student
	{
		private String name;
		private int marks;
		public String getName()
		{
			return name;
		}
		public void setName(String name)
		{
			this.name=name;
		}
		public int getMarks() {
			return marks;
		}
		public void setMarks(int marks)
		{
			this.marks=marks;
		}
	}
		
		public class FirstExecuter
		{
			public static void main(String[] args) {
				
				Student s=new Student();
				s.setMarks(99);
				s.setName("Anshuman");
				
				System.out.println(s.getMarks());
				System.out.println(s.getName());
			
		}
		}
	
		
	

