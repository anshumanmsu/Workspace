package com.practice.checkedd1;

class Account {
	public void getAccount() throws EmailNotFoundException{
		System.out.println("Account.getAccount()");
		
		if(false) {
			throw new EmailNotFoundException("Unable to find Email");
		}
		System.out.println("Account.getAccount()");
	
		
	}
}
class Password{
	public void getPass() throws PasswordNotFoundException {
		System.out.println("Password.getPass()");
		Account acc=new Account();
		try {
			acc.getAccount();
		}
		catch(EmailNotFoundException e) {
			e.printStackTrace();
			throw new PasswordNotFoundException("Unable to get password too");
		}
	}
}

public class Driver1 {
	public static void main(String[] args) {
		Password pass =new Password();
		try {
			pass.getPass();
		} catch (PasswordNotFoundException e) {
			e.printStackTrace();
			System.out.println("Unable to create user");
		}
		System.out.println("Driver1.main()");
	
	}
	

}
