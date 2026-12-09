package com.oops.abstractionPOC1;

public class SavingsAccount implements BankAccount {

	
	private double balance = 5000;

    @Override
    public void deposit(double amount) {

        balance = balance + amount;

        System.out.println("Savings Account Deposit: " + amount);
        System.out.println("Updated Balance: " + balance);
    }

    @Override
    public void withdraw(double amount) {

        if (balance - amount >= MIN_BALANCE) {

            balance = balance - amount;

            System.out.println("Withdrawal Successful: " + amount);

        } else {

            System.out.println("Insufficient Balance");
        }
    }

    @Override
    public void checkBalance() {

        System.out.println("Savings Account Balance: " + balance);
    }

    // Overriding default method
    @Override
    public void calculateInterest() {

        System.out.println("Savings Account Interest: 4%");

        BankAccount.super.calculateInterest();
    }

}
