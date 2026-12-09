package com.langfundamentals.methods;

import java.util.Scanner;

public class TestDemo3 {
    
	void getName(String fname, String lname) {
		System.out.println("My name is "+fname+" "+lname);
	} 
	
	void getAge(int age) {
		System.out.println("my age is :"+age);
	} 
	  
	void getHeight(float height) {
		System.out.println("my height is :"+height);
	} 
	
	void getweight(double weight) {
		System.out.println("my weight is :"+weight);
	} 
	
	void getCity(String city) {
		System.out.println("City name is : "+city);
	} 
	
	void getGender(char gender) {
		System.out.println("Gender is : "+gender);
	}
	public static void main(String[] args) {
		
		TestDemo3 t = new TestDemo3();
		
		Scanner sc  = new Scanner(System.in); 
		
		System.out.println("Enter first name :"); 
		String fname = sc.nextLine(); 
		
		System.out.println("Enter last name :"); 
		String lname = sc.nextLine(); 
		
		System.out.println("Enter age : "); 
	    int age = sc. nextInt(); 
	    
	    System.out.println("enter height :"); 
	    float height = sc.nextFloat();
	    
	    System.out.println("enter weight :"); 
	    double weight = sc.nextDouble();  
	    
	    System.out.println("enter city :");  
	    sc.nextLine();
	    String city = sc.nextLine();
	    
	    System.out.println("Gender is :"); 
	    char gender = sc.next().charAt(0);//Male--->Method chaining
	    
	    t.getName(fname,lname); 
	    t.getAge(age); 
	    t.getweight(weight);
	    t.getHeight(height); 
	    t.getCity( city); 
	    t.getGender(gender); 
	    
	} 
	
}
