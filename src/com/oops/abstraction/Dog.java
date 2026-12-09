package com.oops.abstraction;

public class Dog implements Animal{

	@Override
	public void sound() {
		System.out.println("Dog can Sounds like Boww Boww...");
		
	}

	@Override
	public void eat() {
	    System.out.println("Dog can eat meat and rice");	
		
	}

	@Override
	public void walk() {
		System.out.println("Dog can walk as well as Run fast");
		
	} 
	
	@Override 
	public void run() {
		System.out.println("Dog can run and also jumps");
	} 


	

}
