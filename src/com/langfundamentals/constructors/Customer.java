package com.langfundamentals.constructors; 

class Person{ 
	
	Person(){
		System.out.println("No-arg constructor from Person class");
	}
	
	  public static void main(String[] args) {
		  System.out.println("Main method started from Person class"); 
		  
		  Person p1 = new Person();
	  }
}

public class Customer  extends Person{ 
	
	//in every constructor  super()  presents at first line  and super() calls first bi-defaultly
	Customer(){
		System.out.println("No-arg constructor from Customer class");
	}

	public static void main(String[] args) {
    System.out.println("Main method Started from customer class"); 
    
      Customer c1 = new Customer();
	}

}
