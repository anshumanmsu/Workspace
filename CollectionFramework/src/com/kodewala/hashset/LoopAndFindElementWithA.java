package com.kodewala.hashset;

import java.util.HashSet;
import java.util.Iterator;

public class LoopAndFindElementWithA {
    public static void main(String[] args) {
    	HashSet<String> set=new HashSet<>();
    	set.add("BLR");
    	set.add("Chennai");
    	set.add("Delhi");
    	set.add("Ahemdabad");
    	set.add("Amritsar");
    	set.add("Hyderabad");
    	
    	//Enhanced for loop
    	for(String element:set) {
    		if(element.startsWith("A")) {
    			System.out.println(element);
    		}
    	}
    	//Using iterator
    	Iterator<String> itr=set.iterator();
    	while(itr.hasNext()) {
    		String element=itr.next();
    		
    			if(element.startsWith("A")) {
    				System.out.println("cities started with A are : " + element);
    				
    		}
    	}
    	
    	

    }
        
    }
