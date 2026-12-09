package com.langfundamentals.methods;

public class Calculator {

	public static void main(String[] args) {  		
		Calculator obj = new Calculator();
		obj.calculate(2, 4); 	
	} 	
     int addition(int a, int b) {
		return a + b;
	}
	int subtraction(int a, int b) {
		return a-b;
	} 
	int multiplication(int a, int b) { 
		int c = a*b;
		return c;
	} 
	double division(int a ,int b) {
		return a/b;
	} 
                                                                                                                  
	
	void calculate(int a, int b) {
		int result1 = addition(a,b); 
		System.out.println("Addition : "+result1); 
		
		int result2 = subtraction(result1,2);
		System.out.println("Subtraction : "+result2); 
		
		int result3 = multiplication(result2,6);
		System.out.println("multiplication : "+result3); 
		
		double result4 = division(result3,2); 
		System.out.println("Division : "+result4);
		
	} 
	

}
