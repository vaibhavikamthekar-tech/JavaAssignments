package com.langfundamentals.methods;

import java.util.Scanner;

public class Bank1 {
   
	double balance = 5000;  
	
	void checkCurrentBalance() {
		System.out.println("Couurt Balance Amount is : "+balance);
	} 
	
	void balanceDeposit(double deposit) { 
		if(deposit > 0) { 
		    balance =  balance + deposit; 
		    checkCurrentBalance();
		}else {
			System.out.println("Invalid Amount To Deposit"); 
			checkCurrentBalance();
		}
	} 
	
	void balanceWithdraw(double withdraw) { 
		if (withdraw <= balance) {
			balance = balance - withdraw;  
			checkCurrentBalance();
		}else {
			System.out.println("Balance is Insufficient"); 
			checkCurrentBalance();
		}
		
	}
	
	public static void main(String[] args) {
       System.out.println("Welcome to the Bank"); 
      
       Bank1 b1 = new Bank1(); 
       
       Scanner sc = new Scanner(System.in); 
       
       System.out.println("Enter Deposit Balance : ");  
       double deposit = sc.nextDouble();  
       b1.balanceDeposit(deposit); 
      
       
       
       System.out.println("Enter Withdraw Amount : "); 
       double withdraw = sc.nextDouble();
       
       
       //method call by value  
       b1.balanceWithdraw(withdraw);  
       
       
       
       
	}  
	
   

}
