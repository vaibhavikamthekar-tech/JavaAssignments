package com.oops.abstractionPOC1;

public class CurrentAccount implements BankAccount{

	
	 private double balance = 10000;

	    @Override
	    public void deposit(double amount) {

	        balance += amount;

	        System.out.println("Current Account Deposit: " + amount);
	    }

	    @Override
	    public void withdraw(double amount) {

	        if (balance >= amount) {

	            balance -= amount;

	            System.out.println("Withdrawal Successful: " + amount);

	        } else {

	            System.out.println("Insufficient Balance");
	        }
	    }

	    @Override
	    public void checkBalance() {

	        System.out.println("Current Account Balance: " + balance);
	    }

	    // Uses the default implementation of calculateInterest()
}
