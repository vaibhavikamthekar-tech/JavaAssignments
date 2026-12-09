package com.oops.loanapp;

// Child Class/ Sub Class/ Derived Class 
//Whenever we are working with  Parent and child Relationship, Generally we with 4 Scenarios in 4 Different Requirements
public class HomeLoan extends LoanImpl{

	public static void main(String[] args) {
		
		HomeLoan h1 = new HomeLoan(); 
		
		 double salary = h1.getEmployeeSalary(); 
	      int cibil = h1.getCibilScore();  
		
		if(salary > 500000.00 && cibil >= 300 && cibil <= 900) { 
			System.out.println("Lets check more details for Home Loan"); 
			
			if(h1.isAadharValid() && h1.isPanValid() && h1.isPhoneValid()) {
				System.out.println("Congratulations Your Home Loan got approved : "); 
				System.out.println("Home Loan ROI is : " + h1.getROI());
			}else {
				System.out.println("Something Went Wrong !");
			}
			
		}else {
			System.out.println("Home Loan Got Rejected");
		}

	}

}
