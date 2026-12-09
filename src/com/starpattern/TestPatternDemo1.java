package com.starpattern;

public class TestPatternDemo1 {

	public static void main(String[] args) {
		
		System.out.println("Main method started");  
		
		for(int i = 1; i<=6 ; i++) {
			
			for(int j = 1; j<=i; j++) { 
				
				System.out.print("*");
			} 
			
			System.out.println();
		}
		
		
		System.out.println("Main method ended ");

	}

} 


class TestPattern {
	
	public static void main(String[] args) { 
		
		for(int i = 1; i <= 6; i++) { 
			
			for(int j = 6 ; j >= i; j--) { 
				
				System.out.print("*");
			} 
			System.out.println();
			
		}
	}
	
}
