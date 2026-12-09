package com.javaoperators;

public class TernaryExample {
	
	
	public static void main(String[] args) {
		int a = 100;
		int b = 200;
		int c = 250; 
		int res=(a>b)?((a>c)?a:c):((b>c)?b:c); 
		
		System.out.println("Biggest Number is :"+res); 
		
		
		int d = 500;  
		int e = 600;
		int f = 700;
		
		int check = (d>e)?((d>f)?d:f):((e>f)?e:f);  
		
		System.out.println("Biggest Number is :"+check);
		
		
	}

}
