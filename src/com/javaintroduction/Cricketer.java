//Example : static instance data 

package com.javaintroduction;

public class Cricketer { 
	
	//Declaration of static variables 
	static int countryId;
	static String countryName; 
	
	//Declaration of instance variables 
	int jerseyNo;
	String cricketerName; 
	

	public static void main(String[] args) { 
		System.out.println("main method started");
		//Initialization of static variables
		countryId = 8;
		countryName = "India"; 
		
		//printing static variables 
		System.out.println("Static variables : ");
		System.out.println(countryId); 
		System.out.println(countryName);  
		
		//Creating Object  
		//by using one class you can create n number of objects
		Cricketer c1 = new Cricketer();  
		
		//Initialization of instance variables
		c1.jerseyNo =7;
		c1.cricketerName ="Dhoni";
		
		
		//printing instance variables by using object reference variables 
		System.out.println("Instance variables : ");
		System.out.println(c1.jerseyNo); //0 
		System.out.println(c1.cricketerName); //null
		
		
		
		
		

	}

}
