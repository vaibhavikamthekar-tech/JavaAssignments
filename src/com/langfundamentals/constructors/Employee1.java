package com.langfundamentals.constructors;

public class Employee1 { 
	
	String employeeName;
	double salary;
	String companyName; 
	 
	
	Employee1(String employeeName, double salary,String companyName){
		System.out.println("Three arg Constructor called"); 
		this.employeeName = employeeName;
		this.salary = salary;
		this.companyName = companyName;
	}  
	
	
	void display() { 
		System.out.println("---------------------Employee Details----------------------------");
		System.out.println("Employee Name is : "+employeeName); 
		System.out.println("Employee Salary is : "+salary); 
		System.out.println("Company Name : "+companyName);
	} 
	
	void myMethod(String employeeName, double salary,String companyName) {
		System.out.println("Three arg method called"); 
		this.employeeName = employeeName;
		this.salary = salary;
		this.companyName = companyName;
	}

	public static void main(String[] args) {
      System.out.println("Main method  started");
		
      //initializing values by passing in constructors
      System.out.println();
      Employee1 e1 = new Employee1("Vinnu",80000,"TCS"); 
      e1.display(); 
      
      
      //initializing values calling by method
      System.out.println();
      e1.myMethod("Vaibhavi",100000,"Infosys"); 
      e1.display();
      
      
	}

}
