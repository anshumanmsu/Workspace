package com.kodewala.covariant;

class Durga{
	public Durga  getResult() {
		System.out.println("Anshuman is FAther");
		return new Durga();
		
	}
}
class Ritesh extends Durga{
	@Override
	public Ritesh getResult() {
		System.out.println("Ritesh is child");
		return new Ritesh();
	}
}

public class Driver5 {
	public static void main(String[] args) {
		Ritesh r=new Ritesh();
		r.getResult();
	}

}
