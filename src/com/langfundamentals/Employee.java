package com.langfundamentals;

public class Employee { 
	
	String ename = "vaibhavi"; 
	double msalary = 50000;
	double mgst; 
	double mpf;
	double mnetsalary; 
	
	double agst; 
	double apf; 
	double anetsalary; 
	 
	
	void calculateMonthlyGST(){
		mgst = msalary *3/100; 
		System.out.println("Calculate Monthly GST : "+mgst);
	} 
	
	void calculateMonthlyPF() {
		mpf = msalary * 2 / 100; 
		System.out.println("Calculate Monthly PF : "+mpf);
	}  
	
	void calculateMonthlyNetSalary() {
		mnetsalary = msalary - mgst-mpf;
		System.out.println("Monthly Net salary : "+mnetsalary);  
	}
	 
	void calculateAnnualGST() {
		agst = mgst * 12; 
		System.out.println("Annual GST : "+agst);
		
	} 
	
	void calculateAnnualPF() {
		apf = mpf * 12 ;
		System.out.println("Annual PF : "+apf);
	} 
	
	void calculateAnnualNetSalary() {
		anetsalary = mnetsalary*12;
		System.out.println("Annual Net Salary : "+anetsalary);
	} 
	
	void display() { 
		System.out.println("*********************Employee Salary Details*********************************");
		System.out.println("Employee Name : " +ename); 
		System.out.println("Employee Monthly Salary Without GST & PF Deduction: " + msalary); 
		System.out.println("Employees Net Monthly Salary After Deduction  :" +mnetsalary); 
		System.out.println("Employees Net Annual Salary :" + anetsalary);
	}
	
	
	public static void main(String[] args) { 
		
		Employee e1 = new Employee();
		 e1.calculateMonthlyGST(); 
		 e1.calculateMonthlyPF(); 
		 e1.calculateMonthlyNetSalary();
		 e1.calculateAnnualGST(); 
		 e1.calculateAnnualPF(); 
		 e1.calculateAnnualNetSalary();
         e1.display();
	}

}
