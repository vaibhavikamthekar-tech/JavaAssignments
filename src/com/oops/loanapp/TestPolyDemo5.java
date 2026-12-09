package com.oops.loanapp;

//Find Areas  
//findAreas() using Polymorphism
//Area of Triangle : 0.5 * base * height 
//Area of Square : side * side 
//Area of Rectangle : length * breadth
//Area of Circle :  PI.r*r
public class TestPolyDemo5 {

	public static void main(String[] args) {
       
		TestPolyDemo5 t = new TestPolyDemo5(); 
		System.out.println("Area if Triangle : "+ t.findAreas(5.4,6.7)); 
		
		System.out.println("Area of Square : "+t.findAreas(5.5f)); 
		
		System.out.println("Area of Rectangle : "+t.findAreas(3.5f,78.00)); 
		
		System.out.println("Area of Circle : "+t.findAreas(2.3));
		
		
	} 
	
	double findAreas(double base, double height) { 
		System.out.println("Triangle Info");
		return 0.5 * base * height;
	} 
	
	double findAreas(float side) {
		System.out.println("Square Info"); 
		return side * side;
	} 
	
	double findAreas(float length, double breadth) {
		System.out.println("Rectangle Info"); 
		return length * breadth;
	} 
	
	double findAreas(double r) { 
		System.out.println("Circle Info");
		return Math.PI * r * r;
	}

}
