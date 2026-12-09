package com.oops.abstractionpoc;

public class SalaryAccount extends BankAccount{

	@Override
	public void accountInfo() {
		System.out.println("Account Type : Salart Account");
		
	}

	@Override
	public void calculateInterest() {
		System.out.println("Salary Account Interes : 3.5%");
		
	} 
	
	@Override 
	public void accountRules() {
		System.out.println("Salary Must be creadeted monthly");
	}

}
