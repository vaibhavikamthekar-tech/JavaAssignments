package com.oops.abstractionpoc;

public class SavingsAccount extends BankAccount {

	@Override
	public void accountInfo() {
		System.out.println("Account Type :  Savings Account");
		
	}

	@Override
	public void calculateInterest() {
		System.out.println("Savings Account Interest : 4%");
		
	}  
	
	@Override
	public void accountRules() {
		System.out.println("Minimum balance shoule be maintained");
	} 
	
	public static void savingsBenefits() {
		System.out.println("Savings account provides interest benefits");
	}
	

}
