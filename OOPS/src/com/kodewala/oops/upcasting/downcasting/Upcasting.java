package com.kodewala.oops.upcasting.downcasting;

class InvoiceMgmt
{
	
}
class GSTInvoice extends InvoiceMgmt
{
	
}

public class Upcasting {
	public static void main(String[] args) {
		InvoiceMgmt invoicemgmt =new GSTInvoice();//upcasting means parent class referring to child class obj
		GSTInvoice gstinvoice=(GSTInvoice)new InvoiceMgmt();//downcasting 
	}

}
