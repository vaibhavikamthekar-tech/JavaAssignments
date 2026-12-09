package com.langfundamentals; 
   
    
public class Employee1 { 
	
	String ename; 
	int empid;
	String designation;
	String department;
	double salary;
	String remoteLocation; 
	
	static String companyName = "Suntech Solution";  
	static String companyLocation = "Hi-Tech City"; 
	
	static {
		System.out.println("Welcome To SunTech Solutions! "); 
		System.out.println("Employee HRMS Portal");
		                 
	} 
	
	void displayEmployeeDetails() {
		System.out.println("Employee Name : "+ename); 
		System.out.println("Employee Id : "+empid);
		System.out.println("Employee Designation : "+designation); 
		System.out.println("Employee Department : "+department);
		System.out.println("Employee Salary : "+salary); 
		System.out.println("Employee Remote Location: "+remoteLocation); 
		System.out.println();
	} 
	
	void promoteEmployee(String newDesignation) {
	     designation = newDesignation;
		System.out.println("Employee Promoted To : "+designation);
	} 
	
	void updateSalary() {
		salary = salary + 5000; 
		System.out.println("Updated Salary : "+salary);
	}
	
	void updateEmployeeLocation(String newLocation) {
		remoteLocation = newLocation;
		System.out.println("Updated Employee Location : "+remoteLocation);
	}
	public static void main(String[] args) {
		
		Employee1 e1 = new Employee1();
	    e1.ename = "Vaibhavi"; 
	    e1.empid = 101; 
	    e1.designation = "Java Developer"; 
	    e1.department = "IT"; 
	    e1.salary = 50000; 
	    e1.remoteLocation = "Hyderabad"; 
	    
	    System.out.println("-------------------Employee Details-----------------"); 
	    e1.displayEmployeeDetails(); 
	   
	    System.out.println("-----------------------Now Updating--------------------------");
	    e1.promoteEmployee("senior Java Developer"); 
	    
	    e1.updateSalary(); 
	    
	    e1.updateEmployeeLocation("Bengalore"); 
	    
	    System.out.println(); 
	    System.out.println("--------------Updated Employee Details-----------------"); 
	    e1.displayEmployeeDetails();
	    
		

	}

}
