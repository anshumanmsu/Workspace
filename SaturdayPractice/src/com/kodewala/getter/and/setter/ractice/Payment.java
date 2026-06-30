package com.kodewala.getter.and.setter.ractice;

class Sultan24lpa
{
	private int salary;
	private String companyName;
	private String address;
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}

	
	
}







public class Payment {
	public static void main(String args[])
	{
	Sultan24lpa obj=new Sultan24lpa();
	
	obj.setAddress("Btm layout");
	obj.setSalary(2400000);
	obj.setCompanyName("Microsoft");
	
	System.out.println(obj.getAddress());
	System.out.println(obj.getCompanyName());
	System.out.println(obj.getSalary());
	}
}
