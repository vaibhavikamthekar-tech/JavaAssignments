package com.langfundamentals.constructors;
//this and super example
public class Flower {

	String name = "Jasmin";
	String color = "White";
	
	
	public static void main(String[] args) {
      System.out.println("Main method from Flower class"); 
	}

}


class Rose extends Flower{
	
	String name = "Rose";
	String color = "Red";
	
	public static 
	void main(String[] args) {
	  System.out.println("Main method from Rose class");
		
	  Rose r1 = new Rose(); 
	  r1.roseInfo();
	  	
	} 
	
	void roseInfo() { 
		
		//Printing current class data members  
		//we use this to print current class data
		System.out.println("Current class data");
		System.out.println("Name of the Flower :"+this.name); 
		System.out.println("Color of the Flower : "+this.color); 
		
		//Printing Parent class data members  
		//we use super to print parent class  data
		System.out.println("Parent class data");
		System.out.println("Name of the flower : "+super.name); 
		System.out.println("Color of the flower :"+super.color);
	}
}