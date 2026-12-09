package com.langfundamentals.methods;

//method with no return type and no arguments
public class TestDemo01 { 
	
	static void show() {
		System.out.println("static method called");
	}

	public static void main(String[] args) {
       System.out.println("main method started");  
       
       TestDemo01 t1 = new TestDemo01(); 
 
       t1.display();
       show(); 
       
       
       System.out.println("main method ended");
		
	}  
	
	void display() {
		System.out.println("instance method called");
	}
	
	

}
