package com.oops.loanapp;

import java.util.Scanner;

//Parent class/Super Class/Base Class
public class LoanImpl implements Loan {   
	
	//Dynamic Method Dispatching  
	//This same method I'm going to create inside child class with different behavior
	void hello() {
		System.out.println("Hello Methid called from Loan !! "); 
	}
	
	static Scanner sc = new Scanner(System.in);

	@Override
	public double getEmployeeSalary() { 
		System.out.println("Enter Your Salary : "); 
		double salary = sc.nextDouble();
		return salary;
	} 
	
	@Override
	public int getCibilScore() {
		System.out.println("Enter your CIBIL SCORE : "); 
		int cibil = sc.nextInt();
		return cibil;
	} 
	
	@Override
	public double getROI(){
		double roi = 14.0;
		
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
	
	@Override
	//1234 6578 5657
	public boolean isAadharValid() {
	System.out.println("Enter Your Aadhar Card Number : ");
		String aadhar = sc.next(); 
		boolean aadharStatus = aadhar.matches("[2-9]{1}[0-9]{11}");
		return aadharStatus;
		
	} 
	
	@Override
	// ABCDE1234G
	public boolean isPanValid() {
		System.out.println("Enter Your PAN number : "); 
		String pan = sc.next(); 
		boolean panStatus = pan.matches("[A-Z]{5}[0-9]{4}[A-Z]{1}");  
		return panStatus;
	} 
	
	@Override
	public boolean isPhoneValid() {
		System.out.println("Enter Your Phone Number : "); 
		String phone = sc.next(); 
		boolean phoneStatus = phone.matches("[6-9]{1}[0-9]{9}"); 
		return phoneStatus;
	}

}
