package com.oops.loanapp;

public class TestVarArgs {

	public static void main(String[] args) {
     
		TestVarArgs t = new TestVarArgs();
		t.addition();  
		t.addition(10); 
		t.addition(10, 20); 
		t.addition(10,20,30); 
		t.addition(10,20,30,40); 
		t.addition(10,20,30,40,50);
	
		
	}  
	
	void addition() {
		System.out.println("This is no arg method");
	} 
	
	void addition (int... a) {
		
		int sum = 0; 
		
		for(int n : a) {
			sum = sum + n;
		} 
		
		System.out.println("Addition of numbers : "+sum);
	}
	
	
	

}
