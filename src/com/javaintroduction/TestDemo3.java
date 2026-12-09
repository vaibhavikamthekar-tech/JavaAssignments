package com.javaintroduction;

public class TestDemo3 {

	public static void main(String[] args) {
		
		System.out.println("main method started"); 
		
		TestDemo3 c1 = new TestDemo3(); 
		TestDemo3 c2 = new TestDemo3(); 
		TestDemo3 c3 = new TestDemo3(); 
		TestDemo3 c4 = new TestDemo3(); 
		
		//c1 = null;//nullifying the object 
		
		//Runs the garbage collector in the java virtual machine  
		// System.gc(); 
		
			
		//object is created  
		
		System.out.println(c1); 
		System.out.println(c2); 
		System.out.println(c3); 

		

	}

}
