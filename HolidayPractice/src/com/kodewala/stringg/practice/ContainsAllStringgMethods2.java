package com.kodewala.stringg.practice;

public class ContainsAllStringgMethods2 {
	public static void main(String[] args) {
		String s1="kodewala";
		char[] arr=s1.toCharArray();
		
		for(char c:arr) {
			System.out.println(c);
		}
		
		String str="Anshuman,Sultan,Ritesh,Alok";
		
		String[] arrName=str.split(",");
		
		for(String s:arrName) {
			System.out.println(s);
		}
	
	}
	
	}


