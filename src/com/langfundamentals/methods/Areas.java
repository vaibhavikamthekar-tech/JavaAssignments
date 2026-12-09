package com.langfundamentals.methods; 
// With Return Type + With Parameters 
//Area Of Triangle : 5.0 * base * height
//Area Of Rectangle : length * breadth
//Area Of Square : side * side
//Area Of Circle : PI * r * r

import java.util.Scanner;

public class Areas { 
	
	public static void main(String[] args) {  
		
		Scanner sc = new Scanner(System.in);
		Areas a1 = new Areas(); 
		
	   System.out.println("Enter Base : "); 
	   float base = sc.nextFloat();  
	   System.out.println("Enter Height : "); 
	   float height = sc.nextFloat(); 
	   float aroftri = a1.areaOfTriangle(base, height);
	   System.out.println("Area Of Triangle is : "+aroftri); 
	   System.out.println("**************************************************");
		
	   System.out.println("Enter Length : "); 
	   double length = sc.nextDouble();
	   System.out.println("Enter Breadth : "); 
	   double breadth = sc.nextDouble(); 
	   double arofrect = a1.areaOfRectangle(length,breadth);
       System.out.println("Area Of Rectangle is : "+arofrect); 
       System.out.println("***************************************************");
       
       System.out.println("Enter Radius : "); 
       double radius = sc.nextDouble();
       double arofcir = a1.areaOfCircle(radius); 
       System.out.println("Area Of Circle is : "+arofcir); 
       System.out.println("**************************************************"); 
       
       System.out.println("Enter Side :"); 
       double side = sc.nextDouble();
       double arofsq = a1.areaOfSquare(side); 
       System.out.println("Area Of Square is : "+arofsq);  
       
	}  
	
	double areaOfSquare(double s) {
		return (s * s); 
		
	}
	
	
	double areaOfCircle(double r) { 
		double circle = Math.PI * r * r;
		return circle; 
	}
	
	float areaOfTriangle(float b , float h) {
		float triangle = (float) (5.0 * b * h) ; 
		return triangle;
	} 
	
	double areaOfRectangle(double l , double b ) {
		double rectangle = l* b ; 
		return rectangle;
	}

}
