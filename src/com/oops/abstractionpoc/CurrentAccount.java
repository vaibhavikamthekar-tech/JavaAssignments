package com.oops.abstractionpoc;

public class CurrentAccount extends BankAccount {

	@Override
	public void accountInfo() {
         System.out.println("Account Type : Current Account");		
	}

	@Override
	public void calculateInterest() {
		System.out.println("Cuttent Account Interest : 0%");
		
	} 
	
	@Override 
	public void accountRules() {
		System.out.println("Overdraft facility is available as per eligibility");
	}

}
