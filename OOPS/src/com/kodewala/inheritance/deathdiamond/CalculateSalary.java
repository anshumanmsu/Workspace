package com.kodewala.inheritance.deathdiamond;

class EmployeeSalary
{
	public void salaryDetails(int baseSalary)
	{
		System.out.println("Salary " +baseSalary);
	}
	public void salaryDetails(int baseSalary,int bonus)
	{
		int total=baseSalary+bonus;
		System.out.println("Salary "+total);
	}
 	public void salaryDetails(int baseSalary,int bonus,int incentives)
	{
		int total=baseSalary+bonus+incentives;
		System.out.println("Salary "+total);
	}

}

public class CalculateSalary {
	public static void main(String[] args) {
		EmployeeSalary employeesalary=new EmployeeSalary();
		employeesalary.salaryDetails(5000);
		employeesalary.salaryDetails(50000,4000);
		employeesalary.salaryDetails(800,9000,1000);
	}

}
