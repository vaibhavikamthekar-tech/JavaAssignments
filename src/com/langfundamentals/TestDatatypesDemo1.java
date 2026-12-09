package com.langfundamentals;

import java.math.BigInteger; 

class Student{
	 int sage;
	 String sname; 
	 Address address;
	
} 

class Address{
	 String city;
}

public class TestDatatypesDemo1 { 
	
	String name = "Vaibhavi";
	BigInteger bi = new BigInteger("8956791275"); 
	 
	//Student s1 = new Student();

	public static void main(String[] args) { 
		System.out.println("main method started");
       
		Student s1 = new Student();  
		s1.address = new Address();
		s1.address.city = "Hyderabad";
		s1.sage = 20;
		s1.sname = "Priya";
		
		System.out.println(s1.address.city);
		System.out.println(s1.sage); 
		System.out.println(s1.sname); 
		System.out.println();
	}

}
