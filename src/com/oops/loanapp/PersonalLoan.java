package com.oops.loanapp;

//Child Class/ Sub Class/ Derived Class
import java.util.Scanner;

public class PersonalLoan extends LoanImpl { 
	
	static Scanner sc = new Scanner(System.in);	 
	
	void hello() {
		System.out.println("Hello Method called from PersonalLoan !! "); 
	}
	
	void getPersonalLoanDocumentInfo() {
 	   System.out.println("All documents have  been Received Successfully");
    }  
	
	//I was not satisfy with my parent class(LoanImpl) functionality so i override the getROI i write my own functionalities
	@Override
	public double getROI(){ 
		System.out.println("ROI called from PersonalLoan");
		double roi = 16.0;
		
		int cibil = getCibilScore();
		
		if(cibil > 800 && cibil <=900) {
			System.out.println("Excellent : strong credit profile, best loan terms."); 
			roi = roi - 5; //9
		} 
		else if(cibil > 760 && cibil <= 800) {
			System.out.println("Very Good : High approval chances, competitive rates. ");
			roi = roi - 4;//10
		} 
		else if(cibil > 700    && cibil <= 760) {
			System.out.println("Good : Eligible for most loans with decent terms."); 
			roi -= 3;//11
		} 
		else if(cibil > 600 && cibil >= 700) {
			System.out.println("Average : May get loans but at higher interest.");
			roi -= 1;//13
		} 
		else if(cibil > 300 && cibil >= 600) {
			System.out.println("Poor : High Risk; loan applications often rejected."); 
			
		} 
		else {
			System.out.println("Invalid Cibil !!");
		} 
		
		return roi; 
					
	} 
  
	public static void main(String[] args) {
       System.out.println("Welcome to Vinnu's Loan Banking !!");  
       
        // Q) Can we store child object into parent reference...? 
        // Yes !! this process will consider as UP-casting.
       
       // Q) Why we need Up-Casting...? 
       //To Achieve Abstraction with Dynamic Method Dispatching.
       
       // Q) What is Dynamic  Method Dispatching ..?
       //Whenever we create Child Object and store it into Parent reference 
       //we can access only parent class functionalities but if the child class contains 
       //the same method created in the parent(Overridden) then child class method only can execute is the 
       //process called Dynamic Method Dispatching.
       
       //Scenario 3: 
       //By using child object and parent reference 
       //we can access only parent class functionalities 
       LoanImpl l2 = new PersonalLoan();   
       //The method getPersonalLoanDocumentInfo() is undefined for the type Loan
       //l2.getPersonalLoanDocumentInfo();  
       //Here child hello() method will execute is called DMD 
       l2.hello();
       
       //Scenario 2:
       //By using Parent Object and Parent Reference 
       //We can access only Parent class Functionalities
       Loan l1 = new LoanImpl();
        
      //Scenario 1:
      //By using child object and child reference 
      //we can call both parent and child class functionalities
       PersonalLoan p1 = new PersonalLoan();
        
       double salary = p1.getEmployeeSalary(); 
       int cibil = p1.getCibilScore();  
       
       if(salary >= 10000000.00 && (cibil >= 300 && cibil <= 900)) {
    	   System.out.println("Lets Check more details : ");  
    	   
    	   if(p1.isAadharValid() && p1.isPanValid() && p1.isPhoneValid()) {
    		   System.out.println("Congratulations !! Your Loan got approved!!"); 
    		   System.out.println("Your Loan Reate of Interest is : "+p1.getROI()); 
    		   p1.getPersonalLoanDocumentInfo(); 
    		   
    	   }else {
    		   System.out.println("Something Went wrong with personal Details !! Can you re check once ");
    	   } 
       }else {
    	   System.out.println("Your Loan got rejected");
       }
       
       
	} 
	
	

}
