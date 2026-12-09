//WAP to print the area of Triangle, Rectangle, Circle, square  
//triangle : 0.5*base*height 
//Rectangle : Length*Breadth 
//square : side* side 
//circle : PI*r*r
package com.langfundamentals.methods;

import java.util.Scanner;

//With Return type + With Arguments
public class TestDemo5 {
    static Scanner sc = new Scanner(System.in); 
    
    
	public static void main(String[] args) {
         System.out.println("Main method started");  
         TestDemo5 t1 = new TestDemo5();
         System.out.println("*****************************Areat of Triangle******************************");   
         System.out.println("Enter Base:");
         double b = sc.nextDouble();  
         
         System.out.println("Enter Height:");
          double h = sc.nextDouble(); 
          
          double arftri = t1.areaOfTriangle(b, h); 
          System.out.println("Area of Triangle is : "+arftri);
           
          System.out.println("*******************************Area of Circle******************************");  
          System.out.println("Enter Radius: ");
          double r = sc.nextDouble(); 
          
          double arofcir = t1.areaOfCircle(r); 
          System.out.println("Area of Circle is :" +arofcir); 
          
          System.out.println("******************************Area of Square*****************************");  
          System.out.println("Enter side 1 :");
          double side1 = sc.nextDouble(); 
          
          System.out.println("Enter Side 2 :"); 
          double side2 = sc.nextDouble(); 
          double aofsqu = t1.areaOfSquare(side1,side2);
          System.out.println("Area of Square :"+aofsqu ); 
    
          System.out.println("*********************************Area of Rectangle************************"); 
          System.out.println("Enter Length : "); 
          double length = sc.nextDouble(); 
          
          System.out.println("Enter Breadth : "); 
          double breadth = sc.nextDouble();
          
          double aofrec = t1.areaOfRectangle(length, breadth);
          System.out.println("Area Of Rectangle : "+aofrec);
          
         
         System.out.println("Main method ended"); 
	} 
	
	double areaOfCircle(double radius) { 
		double circle = Math.PI *radius *radius;
		return circle;
	}
	
      
	double areaOfTriangle(double base, double height) { 
		double triangle = 0.5*base*height;
		return triangle;
	} 
	
	double areaOfSquare(double side1 , double side2) { 
		double square = side1*side2;
		return square;
	}
    
	double areaOfRectangle(double length, double breadth) {
		double rectangle = length*breadth; 
		return rectangle;
	}
}
