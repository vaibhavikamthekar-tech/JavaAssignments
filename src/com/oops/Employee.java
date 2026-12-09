package com.oops;
//This is called fully encapsulated class
//DTO : Data Transfer Object 
//POJO : Plain Old Java Object
public class Employee {  
	
	
	//by using default access modifier we can access the data from one class to another class within same package
	 int id; 
	 String name; 
	 double salary;  
	
	
	 //by using private access modifier we can access data within the class only
	 private int age;
	 private String gender;
	 private double height;  
	 
	 
	 
	 @Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", age=" + age + ", gender=" + gender
				+ ", height=" + height + "]";
	}

	//creating no-arg constructor
	 public Employee(){
		 
	 }

	//creating parameterized constructor 
	public Employee(int age, String gender, double height){
		 this.age = age; 
		 this.gender= gender;
		 this.height = height;
		 
	 }
	 
	 //We can provide the controlled access using the setter and getter method and we can set(modify) and get(fetch) private data
	 //This is called controlled access
	 public void setAge(int age) {
		 this.age = age;
	 } 
	   
	 public int getAge() {
		 return age;
	 } 
	 
	 public void setGender(String gender) {
		 this.gender = gender +" Vcube";
	 } 
	 
	 public String getGender() {
		 return gender;
	 } 
	 
	 public void setHeight(double height) {
		 this.height = height + 00000;
	 } 
	 
	 public double getHeight() {
		 return height;
	 }
	
    
}
