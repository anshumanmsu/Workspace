package com.kodewala.interfacee.solve.deathofdia;

interface IFlipkart {
	default void pay() {
		System.out.println("IFlipkart.pay()");
	}

}
