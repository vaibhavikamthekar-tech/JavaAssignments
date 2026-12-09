package com.oops;

public class Developer extends Employee1 { 
	
	public void myProperty(){
		System.out.println("Programming Language is the language which helps to build the Web-Application");
	} 
	public void  empDetails() { 
		Employee1 ee = new Employee1(); 
		System.out.println("Id of the Employee: " +ee.employeeId); 
		System.out.println("Name of the Employee : "+ee.employeeName);
		System.out.println("Salary of the Employee : "+ee.salary);
		
	}

	public static void main(String[] args) { 
		
		Developer d1 = new Developer();
		d1.myProperty();
		d1.empDetails();
     
	}

}
