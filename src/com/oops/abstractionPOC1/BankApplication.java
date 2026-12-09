package com.oops.abstractionPOC1;

public class BankApplication {

	public static void main(String[] args) {
		
		 // Access interface variables
        System.out.println(BankAccount.BANK_NAME);
        System.out.println(BankAccount.MIN_BALANCE);

        System.out.println("-------------------------");

        // Static method
        BankAccount.bankPolicy();

        System.out.println("-------------------------");

        // Savings Account
        BankAccount savings = new SavingsAccount();

        savings.deposit(5000);

        savings.withdraw(2000);

        savings.checkBalance();

        savings.calculateInterest();

        savings.printAccountDetails();

        System.out.println("-------------------------");

        // Current Account
        BankAccount current = new CurrentAccount();

        current.deposit(3000);

        current.withdraw(2000);

        current.checkBalance();

        // Uses inherited default method
        current.calculateInterest();

        current.printAccountDetails();
    

	}

}
