package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestUnChExceptionDemo1 {

	public static void main(String[] args) {
		
		System.out.println("Main method started"); 
		
	    Scanner sc = new Scanner(System.in);  
	    
	  try {
	    System.out.println("Enter a number"); 
	    int a = sc.nextInt(); 
	    
	    System.out.println("Enter second number"); 
	    int b = sc.nextInt();
	    
	    try {
	    	  System.out.println("in try");
	    	  System.out.println(a/b);
	    } 
	    catch(Exception e) { 
	    	System.err.println("in catch");
	    	System.err.println("Dont send Zero's"); 
	    	e.printStackTrace();
	    } 
	    
	 }catch(InputMismatchException i) {
		  System.out.println("Something went wrong please give proper input"); 
		  i.printStackTrace();
	 }
	     
	    System.out.println("Hello guys, Have a nice day !!"); 
	    System.out.println("Hello guys, Have a nice day !!"); 
	    System.out.println("Hello guys, Have a nice day !!"); 
	    System.out.println("Hello guys, Have a nice day !!");
	    System.out.println("Main method ended");
	    
	  

	}

}
