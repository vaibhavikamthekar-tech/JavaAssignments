package com.oops.loanapp;

public class CarLoan extends LoanImpl{ 
	
	void hello(){
		System.out.println("Hello method from CarLoan class : ");
	}

	public static void main(String[] args) { 
		System.out.println("Welcome to the car Loan");
		
		CarLoan c1 = new CarLoan(); 
		
		double salary = c1.getEmployeeSalary();
		int cibil = c1.getCibilScore(); 
		 
		if(salary > 100000.00 && (cibil >=300 && cibil <=900)) {
			System.out.println("Continue with the next process"); 
			
			if(c1.isAadharValid() && c1.isPanValid() && c1.isPhoneValid()) {
				System.out.println("Congratulations Your Car Loan got approved"); 
				System.out.println("Your Rate of Interest is : "+c1.getROI());
			}else {
				System.out.println("Some this went Wrong");
			}
		}else {
			System.out.println("Your Car Loan Get Rejected");
		}
	
     
	}

}
