package com.javaintroduction;

public class Employee { 
	
	int eid= 101;
	String ename = "unknown"; 
	
	static String orgName = "VCube";

	
	public static void main(String[] args) { 
		System.out.println("Employee Info"); 
		
		//local variable if we are trying to access without assigning the value to it then it throw compile time error 
		//whenever we are trying to access
		//so must initialize the local variable 
		int i ;
		//System.out.println(i);
		 
		String orgName = "Vinnu"; 
		System.out.println(orgName); 
		
		Employee e1 = new Employee();
		
		//we can access static data directly , by using  class name & by using object reference variable.
		System.out.println(orgName); 
		System.out.println(Employee.orgName); 
		System.out.println(e1.orgName); 
		
		//we can access instance data only by using object reference variable 
		System.out.println(e1.eid); 
		System.out.println(e1.ename); 
		

	}

}
