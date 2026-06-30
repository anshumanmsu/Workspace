package com.kodewala.hashset;

import java.util.HashSet;
import java.util.Set;

class Name{
	String name;
	Name(String name){
		this.name = name;
	}
	
	public int hashCode() {
		return 12345;
	}
}

public class CheckCollision
{

	public static void main(String[] args) 
	{
		
		Set<Name> c = new HashSet<Name>(64);
		
		Name name1 = new Name("s1");
		Name name2 = new Name("s2");
		Name name3 = new Name("s3");
		Name name4 = new Name("s4");
		Name name5 = new Name("s5");
		Name name6 = new Name("s6");
		Name name7 = new Name("s7");
		Name name8 = new Name("s8");
		Name name9 = new Name("s9");
		Name name10 = new Name("s10");
		Name name11 = new Name("s11");
		Name name12 = new Name("s12");
		System.out.println(c);
		
		c.add(name1);//1
		c.add(name2);//2
		c.add(name3);//3
		c.add(name4);//4
		c.add(name5);//5
		c.add(name6);//6
		c.add(name7);//7
		c.add(name8);//8
		c.add(name9);//9
		c.add(name10);//10
		c.add(name11);//11
		c.add(name12);//12
		c.remove(name1);
		c.remove(name2);
		c.remove(name3);
		c.remove(name4);
		c.remove(name5);
		c.remove(name6);
		c.remove(name7);
		c.remove(name8);
		c.remove(name9);
		c.remove(name10);
		c.remove(name11);
		System.out.println(c);

	}

}