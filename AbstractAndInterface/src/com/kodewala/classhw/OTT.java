package com.kodewala.classhw;

interface IOTT {
	public abstract void signUp();
	public abstract void login();
	public abstract void subscribe();
	public abstract void cancelSubscription();
	public abstract void addMembers();
	public abstract void improveQuality();
}

class HotStar implements IOTT {
	@Override
	public void signUp() {
	 System.out.println("HotStar.signUp()"); 
	}
	
	public void login() {
	 System.out.println("HotStar.login()"); 
	}
	
	public void subscribe() { System.out.println("HotStar.subscribe()"); }

	public void cancelSubscription() { System.out.println("HotStar.cancelSubscription()"); }
	
	public void addMembers() { System.out.println("HotStar.addMembers()");
	}
	public void improveQuality() { 
		System.out.println("HotStar.improveQuality()"); }
}

class Netflix implements IOTT {
	@Override
	public void signUp() { 
		System.out.println("Netflix.signUp()"); }
	
	public void login() { System.out.println("Netflix.login()"); }
	
	public void subscribe() { System.out.println("Netflix.subscribe()"); }
	
	public void cancelSubscription() { System.out.println("Netflix.cancelSubscription()"); }
	
	public void addMembers() { System.out.println("Netflix.addMembers()"); }
	
	public void improveQuality() { System.out.println("Netflix.improveQuality()"); }
}

class SonyLiv implements IOTT {
	@Override
	public void signUp() { 
		System.out.println("SonyLiv.signUp()"); 
	}
	
	public void login() {
     System.out.println("SonyLiv.login()"); 
	}

	public void subscribe() {
	System.out.println("SonyLiv.subscribe()"); 
	}

	public void cancelSubscription() {
	System.out.println("SonyLiv.cancelSubscription()"); 
	}
	
	public void addMembers() {
	System.out.println("SonyLiv.addMembers()"); 
	}

	public void improveQuality() { System.out.println("SonyLiv.improveQuality()"); }
}

public class OTT {
	public static void main(String[] args) {
		
		IOTT iott = new Netflix();
		iott.login();
		iott.subscribe();
	}
}