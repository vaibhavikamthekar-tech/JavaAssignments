package com.oops.loanapp; 

class Animal{ 
	
	final String sound() {
		return "Bow Bow...";
	}
	 
    
	
} 

class Dog extends Animal{  

	 
	void eat() {
		System.out.println("Dog eats biscuits");
	}
	 
    public void sound1() {
		System.out.println("Bhoww Bhoww Uffff....");
	 } 	
	
}  

abstract class Cat extends Dog{
	
	@Override 
	abstract void eat() ;
	
}

public class TestDemo {

	public static void main(String[] args) { 
		
		Animal n1 = new Animal() ; 
		System.out.println(n1.sound());
	
        
       
       
	}

}
