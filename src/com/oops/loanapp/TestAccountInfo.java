package com.oops.loanapp; 

//Parent / super/ base class
class Account{ 
	
	double balance = 10000; 
	long accountNumber ;
	
	
   void openAccount() {
	   System.out.println("Welcome to Vcube banking"); 
	   System.out.println("Your Account has been successfully created");
   } 
   
   void displayAccountDetails() {
	   System.out.println("Your Account details are below");
   }
		
	
} 

//Child/ sub / Deriver class
class BankAccount  extends Account{ 
	
	void deposit(double amount) { 
		System.out.println("Your Deposit amount is : "+ amount);
		balance += amount;  
		checkBalance();
	} 
	
	void withdraw(double amount) { 
		System.out.println("Your withdraw amount is : "+amount);
		balance -= amount;
		checkBalance();
	} 
	
	void checkBalance() {
		System.out.println("Your Current balance is : "+ balance);
	}
	
}

public class TestAccountInfo {

	public static void main(String[] args) {
		System.out.println("Welcome to Vinnus Banking");
		BankAccount b1 = new BankAccount(); 
		b1.openAccount(); 
		b1.displayAccountDetails();
		b1.deposit(5000);
        System.out.println("Thank You !! Visit Again");
	}

}
