package com.oops.loanapp;


class Human{ 
	
	Human(){
		System.out.println("Human no arg constructor called");
	}
} 

class Person { 
	
	Person(){
		System.out.println("Person no arg constructor called");
	}
	
} 

class Employee extends Person{ 
	
	Employee(){
		System.out.println("Employee no arg constructor called");
	}
	
	
}

public class TestDemo1 {

	public static void main(String[] args) {  
		System.out.println("Main method started");

		Employee e1 = new Employee();
		
	}

}
