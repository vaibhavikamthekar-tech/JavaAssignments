package com.langfundamentals.methods;

import java.util.Scanner;

public class TestDemo4 { 
	Scanner sc = new Scanner(System.in);														

	public static void main(String[] args) {
       System.out.println("main method started "); 
        
       TestDemo4 t4 = new TestDemo4();
       
       double sal = t4.getEmployeeSalary();
       double bon =  t4.getBonus(); 
       
       System.out.println("Total salary : " +(sal + bon));
       
       
       System.out.println("main method ended");
		
	} 
	
	double getEmployeeSalary() { 
		//instead of creating scanner class object again and again you can write only once in a class level with static keyword
		//Scanner sc = new Scanner(System.in);  
		System.out.println("Enter The salary : ");
		double salary= sc.nextDouble();
		return salary;
	} 
	
	double getBonus() {  
		//Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Bonus"); 
		double bonus = sc.nextDouble();
		return bonus;
	}

}
