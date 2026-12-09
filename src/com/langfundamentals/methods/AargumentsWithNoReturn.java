package com.langfundamentals.methods;

public class AargumentsWithNoReturn { 
	  
	void addition(int a, int b ) {
		System.out.println("Addition of two numbers is : "+(a+b));
	}
 
	void subtraction(double a , float b ) {
		System.out.println("Subtraction of two numbers is : "+(a-b));
	}  
	
	void multiplication(float a , int b) {
		System.out.println("Multiplication of two is : "+(a*b));
	}
	
	void modulus(double a , float b ) {
		System.out.println("Modulus of two numbers : "+(a/b));
	} 
	
	void reminder(double a,double b ) {
		System.out.println("Reminder of two numbers "+(a%b));
	}
	public static void main(String[] args) {
        
		AargumentsWithNoReturn a1 = new AargumentsWithNoReturn();
		
		a1.addition(10, 8);  
		a1.subtraction(2.4, 5); 
		a1.multiplication(3, 2); 
		a1.modulus(5.0, 6); 
		a1.reminder(79.0,6); 
		
		
		
		
	}

}
