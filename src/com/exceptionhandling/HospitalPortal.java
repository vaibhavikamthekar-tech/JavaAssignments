package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class HospitalPortal {

	public static void main(String[] args) {
      
		
		Scanner sc = new Scanner(System.in);  
		
	 try {
		System.out.println("Enter a patient id"); 
		int pid = sc.nextInt(); 
		
		try {
			System.out.println("Enter reason of sickness"); 
			String sickreason = sc.next(); 
			
			try {
				System.out.println("Enter pay amount"); 
				double bill = sc.nextDouble();
			} 
			catch(InputMismatchException m) {
				System.out.println("Enter correct amount");
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				
	
			} 
		} 
		catch(InputMismatchException m) {
			System.out.println("Please enter correct reason of sickness"); 
			 m.printStackTrace(); 
		}
	 } 
	 catch(InputMismatchException m) {
		 System.out.println("Please enter correct Patient id"); 
		 m.printStackTrace(); 
	 }
		
	
		
	}

}
