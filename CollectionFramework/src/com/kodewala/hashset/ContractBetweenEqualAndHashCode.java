package com.kodewala.hashset;

public class ContractBetweenEqualAndHashCode {
	public static void main(String[] args) {
		String s1="Kodewala";
		String s2="Kodewala";
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		System.out.println(s1.equals(s2));//if object is equal hashcode must be same...
		
		String s3="Ea";
		String s4="FB";
		
		System.out.println(s3.hashCode());
		System.out.println(s4.hashCode());
		
		System.out.println(s3.equals(s4));//if hashcode is same object may or may not be equal...
	}

}
