package com.oops.abstractionpoc;

public class TestBank {

	public static void main(String[] args) {
		
		System.out.println("Bank Name : "+BankAccount.bankName); 
		
		System.out.println("Welcome to ABC National Bank"); 
		
		System.out.println("\nSavings Account Information"); 
		
		//Upcasting 
		BankAccount s = new SavingsAccount(); 
		
		s.accountInfo();
		s.deposit();
		s.withdraw();
		s.calculateInterest();
		s.checkBalance();
		s.accountRules();  
		
		SavingsAccount.savingsBenefits();  
		
		  
		
		System.out.println("\nCurrent Account Information"); 
		
		BankAccount c = new CurrentAccount();
		
		c.accountInfo(); 
		c.deposit();
		c.withdraw();
		c.calculateInterest();
		c.checkBalance();
		c.accountRules(); 
		
		System.out.println(); 
		
		System.out.println("Salary Account Information"); 
		
		BankAccount sal = new SalaryAccount();
		
		sal.accountInfo();
		sal.deposit();
		sal.withdraw();
		sal.calculateInterest();
		sal.checkBalance();
		sal.accountRules();
		
		BankAccount.bankServices();
		
		
		

	}

}
