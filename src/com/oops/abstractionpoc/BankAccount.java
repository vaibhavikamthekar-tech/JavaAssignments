package com.oops.abstractionpoc;

public abstract class BankAccount { 
	
	static String bankName = "ABC National Bank"; 
	
	double balance = 10000;
	
	public abstract void accountInfo(); 
	
	public abstract void calculateInterest();
	
	public void deposit() {
		System.out.println("Amount deposited successfully");
	} 
	
	public void withdraw() {
		System.out.println("Amount withdrawn successfully");
	} 
	
	public void checkBalance() {
		System.out.println("Available Balance : "+balance);
	}  
	
	public void accountRules() {
		System.out.println("Follow bank rules and regulations");
	}
	
	public static void bankServices() {
		System.out.println("Bank provides online banking services");
	}
	

}
