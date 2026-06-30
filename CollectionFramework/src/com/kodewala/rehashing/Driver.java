package com.kodewala.rehashing;

import java.util.HashSet;

public class Driver {
	public static void main(String[] args) {
		HashSet<String> set=new HashSet<>();
		
		set.add("Blr");
		set.add("che");
		set.add("kol");
		set.add("chi");
		set.add("mum");
		set.add("sln");
		set.add("lko");
		set.add("pyg");
		set.add("tri");
		set.add("viz");
		set.add("hyd");
		set.add("bhu");
		
		System.out.println(set);
		
		set.add("maly");
		System.out.println(set);
	}

}
