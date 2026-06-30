package com.kodewala.inheritance.deathdiamond;

class Bank
{
 void bankDetails(String name,String address)	
{
	System.out.println("Printing bank details");
}

}

class BankEmployee extends Bank
{
 	public void employeeDetails(String employeeName,String employeeAddress)
 	{
 		System.out.println("Printing employee details");
 	}
 	
}
class BankManager extends Bank//if we try extends Bank,BankEmployee then it will show error as one child can't have 2 parent
{
	void managerDetails(String managerName,int managerNumber)
	{
		System.out.println("manager details");
	}
}






public class DeathDiamond {

}
