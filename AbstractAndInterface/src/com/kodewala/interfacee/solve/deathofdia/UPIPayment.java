package com.kodewala.interfacee.solve.deathofdia;

public class UPIPayment implements IAmazon,IFlipkart {
	@Override
	public void pay()
	{
		IAmazon.super.pay();//user can call any method by interface.super.method
		IFlipkart.super.pay();//called 2nd method..
	}
	public static void main(String[] args) {
		UPIPayment upipayment=new UPIPayment();
		upipayment.pay();
	}

}
