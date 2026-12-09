package com.oops.abstraction;

public class Monkey implements Animal{

	@Override
	public void sound() {
		System.out.println("Monkey sounds like KhichkhichKhich..........");
		
	}

	@Override
	public void eat() {
		System.out.println("Monkey can eats Banana");
		
	}

	@Override
	public void walk() {
		System.out.println("Monkey can Jump");
		
	} 
	
	@Override
	public void sleep() {
		System.out.println("Monkey can sleep at trees");
	}

}
