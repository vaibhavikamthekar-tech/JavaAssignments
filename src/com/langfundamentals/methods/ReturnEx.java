package com.langfundamentals.methods;

public class ReturnEx { 

	String lname() {
		return "Kohli";
	} 
	
	String fname() {
		return "Virat";
	} 


	public static void main(String[] args) {
       System.out.println("Main method Started"); 
       ReturnEx r1 = new ReturnEx();
       
       String name = r1.fname(); 
       String lnm =  r1.lname(); 
       System.out.println("Cricketers Full Name is : "+name+" "+lnm);
	}

}
