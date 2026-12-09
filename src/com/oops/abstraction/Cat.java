package com.oops.abstraction;

public class Cat implements Animal{

	@Override
	public void sound() {
		System.out.println("Cat can sounds like Meow Meow...");
		
	}

	@Override
	public void eat() {
		System.out.println("Cat can eat rat or Vegetables");
		
	}

	@Override
	public void walk() {
        System.out.println("Cat can walk like cat walk !!");		
	} 
	
	
	public static void breath() {
		System.out.println("Cat must breath");
	}

}
