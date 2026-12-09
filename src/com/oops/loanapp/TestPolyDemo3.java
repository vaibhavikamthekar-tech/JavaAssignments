package com.oops.loanapp;

public class TestPolyDemo3 {

	public static void main(String[] args) {
      
	    System.out.println("Main method started");  
	    TestPolyDemo3 t1 = new TestPolyDemo3();
	    t1.addition(10, 20);
	}
 
	
	void addition() {
		System.out.println("no arg parameter called");
	} 
	
	void addition(int a , int b) {
		System.out.println("int int arg parameter called");
	}  
	
	void addition(int a , float b) {
		System.out.println("int float arg parameter called");
	}
     // if i comment this ambiguity will occurs
	
//	void addition(float a , int b) {
//		System.out.println("float int arg parameter called");
//	} 
	
	void addition(float a , float b) {
		System.out.println("float float arg parameter called");
	}
}
