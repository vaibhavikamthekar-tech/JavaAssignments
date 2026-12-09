package com.langfundamentals.methods;

public class Bank { 
	
	double balance = 10000.00;
	
	void checkBalance() {
		System.out.println("The current balance is : "+ balance);
	}  
	
	void deposit(double amount) { 
		System.out.println("deposit amount is : "+amount);
		balance = this. balance + amount;
		System.out.println();
	}
	
	public static void main(String[] args) {
        System.out.println("main method started"); 
        
        Bank b = new Bank(); 
        b.checkBalance(); 
        
        b.deposit(5000); 
         b.checkBalance(); 
        
        System.out.println("main method ended");
		
	}

}
