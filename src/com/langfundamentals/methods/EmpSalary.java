package com.langfundamentals.methods;
//No - Argument  With Return Value
import java.util.Scanner;

public class EmpSalary { 
	
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
        System.out.println("Employee Salary Details"); 
        
        EmpSalary e1 = new EmpSalary(); 
        
        double salary  = e1.eSalary(); 
        double bonus = e1.eBonus(); 
        System.out.println("This Month Emp's Total Salary is : "+(salary + bonus));
        
	} 
	
	double eSalary() { 
		System.out.println("Enter Employee Salary : ");
		double sal = sc.nextDouble(); 
		return sal;
	} 
	
	double eBonus() {
		System.out.println("Enter Employee Bonus : "); 
		double bon = sc.nextDouble(); 
		return bon;
	}

}
