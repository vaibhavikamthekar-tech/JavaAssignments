package com.oops.loanapp;

public class TestPloyDemo2 {

	public static void main(String[] args) {
      
		System.out.println("Main method started"); 
		
		TestPloyDemo2 t1 = new TestPloyDemo2();
		
		t1.sum(); 
		t1.sum(100); 
		t1.sum(100.0 ,10000);
		
	} 
	
	void sum() {
		System.out.println(100);
	} 
	
	void sum(int n) {
		System.out.println(n);
	} 
	
	void sum(float n) {
		System.out.println(n);
	
	} 
	
	void sum(double n, float m ) {
		System.out.println(n + m);
	}

}
