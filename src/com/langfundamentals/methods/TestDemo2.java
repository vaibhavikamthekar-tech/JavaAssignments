
package com.langfundamentals.methods;

//no-return type with arguments
public class TestDemo2 { 
	
	void subtraction(float f , double d) {
		System.out.println("subtraction called with float and double"); 
		
		double diff = d - f;
		System.out.println("difference of two numbers :" +diff);
	} 
	
	void multiplication(int i1,int i, long l, float f , double d) { 
		
		System.out.println("multiplication of six numbers"); 
		
		double mul =i1* i * l * f * d ; 
		System.out.println("multiplication of the numbers are : "+ mul);
		
	}
    
	void division(float f , float f1) {
		
		System.out.println("Division of two nymbers"); 
		 
		double div = f /f1; 
		System.out.println("division of above numbers are :"+div );
	} 
	
	void modulus(double d1 , int i1) {
		System.out.println("modulus of numers are"); 
		
		double mod = d1 % i1 ;
		
		System.out.println("modulus is : " + mod);
	}
	
	void main(String[] args) {
		System.out.println("main method started");  
		
		//calling the method
		addition();  
		
		addition(10,20);
		
		subtraction(100.5F, 200.8); 
		
		multiplication(78, 55, 56789,3F,223.0);  
		
		division(100,5); 
		
		modulus(97 , 7);
		
		System.out.println("main method ended");

	} 
	        
	//called method
	//no return no argumented method
	void addition() {
		System.out.println("addition with no args");
	} 
	       
	//no return type with argumentented method 
	//if you want call this method then you must need to pass two integer values as an argument while calling then only this method will call
	void addition(int a, int b) {
		System.out.println("addition with int args"); 
		int sum = a+b; 
		System.out.println("sum of two numbers : "+sum);  
		
	}

}
