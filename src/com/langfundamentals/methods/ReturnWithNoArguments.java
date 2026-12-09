package com.langfundamentals.methods;
//Example of Return Type with no Parameters
public class ReturnWithNoArguments {
    int a = 20 ;
    int b = 10;
	
	int show() { 
	    
		return a+b;
	}  
	
	int display() { 
		
		return a-b;
	}  
	
 void calculation() {  
		
		
		int return1 = show();  
		System.out.println("Addition of two numbers is : "+return1);
		int return2 = display(); 
		System.out.println("Subtraction of two numbers is :"+return2);
	} 
	
	
	public static void main(String[] args) {
        
		
		System.out.println("Main method Strated ");
		ReturnWithNoArguments r1 = new ReturnWithNoArguments();
	    r1.calculation(); 
	    
	    System.out.println("Main method Ended");
	} 

}
