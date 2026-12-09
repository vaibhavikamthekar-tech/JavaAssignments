package com.exceptionhandling;

public class TestTryCatchFinallyDemo {

	public static void main(String[] args) {
      
		System.out.println("Main method started"); 
		
		try {
			System.out.println("In try"); 
//			System.out.println(10/0.0);//Infinity 
//			System.out.println(10.0/0); //Infinity
//			System.out.println(10.0/0.0);//Infinity
//			System.out.println(10/0);  //AE /by zero
//			System.out.println(0.0/0.0); //NAN : Not a Number
//			System.out.println(0/0);  //AE /by zero
//			System.out.println(0/0.0); //NaN  
//			System.out.println(0.0/0);//NaN
			System.out.println("Hello");
			
		} 
		catch(ArithmeticException ae) { 
			System.out.println("In catch"); 
			System.out.println(ae.getMessage());
			
		} 
		finally {
			System.out.println("In finally !!");
		} 
		
		System.out.println("main method ended !!");
	}

}
