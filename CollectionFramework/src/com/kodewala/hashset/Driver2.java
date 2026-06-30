package com.kodewala.hashset;

import java.util.HashSet;
import java.util.Set;

public class Driver2 {
	public static void main(String[] args) {
		Set <String> countries=new HashSet<String>();
		
		countries.add("America");
		countries.add("China");
		countries.add("Russia");
		countries.add("India");
		countries.add("Japan");
		countries.add("China");
		
		System.out.println("China".hashCode());//65078583

		System.out.println("China".hashCode());//65078583
		
		int hash="China".hashCode();
		
		hash=hash^(hash>>>16);
		int bucketIndex=(16-1)&hash;
		System.out.println("China stored at "+bucketIndex);
		System.out.println(countries);
		
		
		
	}
	
	

}
