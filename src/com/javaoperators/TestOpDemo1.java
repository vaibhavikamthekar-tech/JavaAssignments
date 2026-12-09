package com.javaoperators;
//Arithmetic Operators Example
import java.util.Scanner;

public class TestOpDemo1 {

	public static void main(String[] args) {  
       
		int a = 10;
		int b = 20;
		
		System.out.println("Addition is -->sum : "+ a + b);//1020  
		System.out.println("Addition is -->sum : "+ (a + b));//30 
		
		//subtraction (-) always works inside bracket otherwise it throws compile time error
		//System.out.println("Subtraction is --> : "+ a - b); 
		System.out.println("Subtraction is -->Diff : "+ (b-a));//10 
		
		//BODMAS
		System.out.println("Multiplication is --->Product : "+ a * b);//200 
		
		int x = 3;
		int y = 80; 
		System.out.println("Division is --->Quotient : "+ x / y); 
		
		System.out.println("Modulus is --->Reminder : "+ x % y); 
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first num : "); 
		float a1 = sc.nextFloat();
		System.out.println("Enter second num : "); 
		float b1 = sc.nextFloat(); 
		
		TestOpDemo1 t1 = new TestOpDemo1();
		double addition = t1.add(a1,b1); 
		System.out.println("Addition of two numbers are : "+addition); 
		
		double subtraction = t1.sub(a1, b1);
		System.out.println("Subtraction of two numbers is : "+subtraction);  
		
		System.out.println("Enter first number");
		int g = sc.nextInt();  
		
		System.out.println("Enter second number"); 
		int h = sc.nextInt();
		
		int multiply = t1.multiplication(g,h); 
		System.out.println("Multtiplication of two numbers are : "+multiply);
		
		int div = t1.division(g,h); 
		System.out.println("Quotient of two numbers is : "+div);
		
		int mod = t1.modulus(g,h);
	    System.out.println("Reminder is   : "+ mod);
	} 
	
	double add(float a , float b) {
	 double sum = a + b; 
		return sum; 
		
	} 
	
    double sub(float s, float v ) {
    	return s-v;	
    } 
    
    int multiplication(int d, int f ) {
    	return d*f;
    } 
    
    int division(int j , int k ) {
    	return j/k;
    } 
    
    int modulus(int l , int m ) {
    	return l%m;
    }

}
