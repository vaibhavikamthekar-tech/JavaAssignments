package com.javaoperators;

public class A {

} 

 class B extends A {
	 
 } 
 
class Test   {
	 
	 public static void main(String[] args) {
		 System.out.println("Main method started");
		 A a1 = new A();
		 B b1 = new B();
		 
		 System.out.println(a1 instanceof A); 
		 System.out.println(b1 instanceof B);  
		System.out.println(b1 instanceof A); 
		System.out.println(a1 instanceof Object); 
		System.out.println(b1 instanceof Object);
	 }	 
 }
