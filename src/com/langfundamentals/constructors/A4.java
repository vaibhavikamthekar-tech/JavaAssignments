package com.langfundamentals.constructors;

public class A4 {

	A4(){
		System.out.println("A");
	}
} 

class B1 extends A4{
	
	B1(){
		this(10);
	     System.out.println("B0");
	}
	
	B1(int x){
		super();
		System.out.println("B1");
	} 
	
	public static void main (String[] args) {
		 new B1();
	}	
	
} 



	

	


