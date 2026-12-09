package com.langfundamentals.constructors;

public class Employee010 {
	
	int eid ;
	String ename ;
	double esal ; 
	
	//called no-arg constructor
	Employee010() {
		System.out.println("No-Arg Constructor Called");  
		eid = 300; 
		ename = "Riya";
		esal = 20000;
		
	} 
	
	Employee010(int eid, String ename,double esal){
		System.out.println("Parameterized constructor called"); 
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
	}
	
	void show() {
		System.out.println(eid); 
		System.out.println(ename); 
		System.out.println(esal);
	}
	
	public static void main(String[] args) {
       System.out.println("Main Method started"); 
       
       Employee010 e1 = new Employee010();//calling to no-arg constructor 
       e1.show(); 
       
       Employee010 e2 = new Employee010(101,"Vinnu",400000); 
       e2.show();
       
       
       
	} 
	
	

}
