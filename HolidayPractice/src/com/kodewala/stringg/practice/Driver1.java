package com.kodewala.stringg.practice;

public class Driver1 {
	public static void main(String[] args) {
		String s1="anshuman";
		String s2=new String("anshuman");
		String s3="anshuman";
		String s4=new String("anshuman");
		
		String s5=s2.intern();
		
		System.out.println(s5==s1);
		
	}
	
	

	

}
