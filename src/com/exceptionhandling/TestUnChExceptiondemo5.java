package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExceptiondemo5 {

	public static void main(String[] args) {
     
		System.out.println("Main method started"); 
		
		try {
			Scanner sc = new Scanner(System.in); 
			System.out.println("Enter a number : "); 
			int a = sc.nextInt(); 
			
			System.out.println("Enter b number : "); 
			int b = sc.nextInt(); 
			
			int c = a/b; 
			
			System.out.println("Welcome !!");  
			System.out.println("Enter a name"); 
			sc.nextLine();  
			String name = sc.nextLine(); //Welcome to Vcube 
			System.out.println(name.charAt(c));	
			
		} 
		catch(ArithmeticException | StringIndexOutOfBoundsException | InputMismatchException ae) {
			System.out.println("In Ex"); 
			System.out.println(ae.getMessage());
		}  
		
		//catch(ArithmeticException ae) {
		//  System.out.println("In AE"); 
		//} catch(StringIndexOutOfBoundsException se){ 
		// System.out.println("In SIE"); 
		
		//when you keep exception catch on the top , we will get below CE. 
		//Unreachable catch block for Arithmetic Exception 
		//It is already handled by the catch block for Exception
	    //}catch(Exception se){
		//System.out.println("In E");
		
		System.out.println("Main method ended");
	}

}
