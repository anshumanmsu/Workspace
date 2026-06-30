package com.kodewala.treeset;

import java.util.TreeSet;

public class TreeSetStart {
	public static void main(String[] args) {
		TreeSet<String> ts=new TreeSet<String>();//not on hashing based no role of equal and hashcode method...
		
		ts.add("BLR");
		ts.add("Chennai");
		ts.add("kolkata");
		ts.add("delhi");
		ts.add("hyderabad");
		ts.add("BLR");
		ts.add("Mysore");
		
		
		System.out.println(ts);
		
	}

}
