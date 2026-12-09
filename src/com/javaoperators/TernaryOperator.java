package com.javaoperators;

public class TernaryOperator {

	public static void main(String[] args) {
		int a = 100;
		int b = 50;
		int max = (a>b)?a:b;
		
		System.out.println("Max Value is : "+max); 
		 
		System.out.println("---------------------------------"); 
		
		int x = 10;
		int y = 20;
		int z = 15;
		
		int max1 = (x>y) ? ((x>z)?x:z) : ((y>z)?y:z);
		System.out.println("Max1 values : " + max1); 
		System.out.println("-----------------------------------"); 
		
		int age = 17;
		String eligible = (age>18)? "Yes" : "No";
		System.out.println("The Person is Eligible for Driving...? " +eligible); 
		
		System.out.println("-----------------------------------");
		int marks = 30;
		String grade = (marks >= 90)?"A" : (marks >= 80)?"B" : (marks >= 70)?"D" :"E" ;
				      
		
		System.out.println("Grade is : "+grade);
				        
	}

}
