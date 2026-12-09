package com.langfundamentals.constructors;

public class Animal {

	Animal(){
		 System.out.println("Animal constructor called");
	} 
	
	public static void main(String[] args) {
       System.out.println("Main method from Animal class");
	}

} 

class Dog extends Animal{  
	
	Dog(){ 
	
		System.out.println("Dog constructor called");
	} 
	
	 {
		System.out.println("This is static block");
	}
	
	public static void main(String[] args) {
	       System.out.println("Main method from Dog class");  
	       
	       Dog d1 = new Dog();
	      
	       System.out.println("Main method ended from dog class");
		} 
	
	
	
}
