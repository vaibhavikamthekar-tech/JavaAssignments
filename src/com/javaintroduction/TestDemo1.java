package com.javaintroduction;

public class TestDemo1 {

	public static void main(String[] args) throws ClassNotFoundException { 
		
		System.out.println("main method started"); 
		
		Class.forName("java.lang.System"); 
		Class.forName("java.lang.String");
		Class.forName("java.util.Scanner");
		System.out.println("main method ended");
		

	}

}
