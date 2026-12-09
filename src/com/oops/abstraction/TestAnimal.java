package com.oops.abstraction;

public class TestAnimal {

	public static void main(String[] args) { 
		System.out.println("Orgnization name is : "+Animal.orgName);

		System.out.println("Welcome to Animal Park !!"); 
		
		System.out.println("Cat information"); 
	
		//Up-Casting is the process of abstraction 
		System.out.println("Cat info.............");
		Animal a = new Cat();
		a.sound();
		a.eat();
		a.walk(); 
		a.sleep(); 
		a.run(); 
		Cat.breath();
		
		System.out.println();
		System.out.println("Dog info.............");
		Animal d = new Dog(); 
		d.sound();  
		d.eat(); 
		d.walk();  
		d.sleep(); 
		d.run(); 
		Animal.breath();
		
		System.out.println(); 
		System.out.println("Monkey Info ..............."); 
		Animal m = new Monkey();
		m.sound(); 
		m.eat();
		m.walk(); 
		m.sleep(); 
		m.run(); 
		Animal.breath();
		
	}
          
}
