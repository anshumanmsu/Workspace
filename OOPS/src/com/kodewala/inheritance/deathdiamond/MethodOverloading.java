package com.kodewala.inheritance.deathdiamond;

class OverloadingExample
{
	private void overloading(int number,String name)
	{
		System.out.println("First ");
	}
	
	void overloading(String name,String rollNo,int mobile)
	{
		System.out.println("second");
	}
	public void overloading(String name,String instituteName)
	{
		System.out.println("third");
	}
}


public class MethodOverloading {
	public static void main(String args[])
	{
		OverloadingExample overloadingexample=new OverloadingExample();
		overloadingexample.overloading("anshuman","durga");
		
		
	}

}
