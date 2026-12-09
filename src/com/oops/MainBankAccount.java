package com.oops;

public class MainBankAccount {

		public static void main(String[] args) {
	       
			BankAccount b1 = new BankAccount();
			
			b1.setAccountHolderName("Dhanush"); 
			System.out.println("Account holder name : "+b1.getAccountHolderName()); 
			
			b1.setBalance(200000.00); 
			System.out.println("Account Balance : "+b1.getBalance());
		}

	
}
