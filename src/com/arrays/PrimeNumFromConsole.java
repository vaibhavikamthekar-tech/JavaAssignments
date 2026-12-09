package com.arrays;

import java.util.Scanner;

public class PrimeNumFromConsole {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array Size :" );  
		
		int size = sc.nextInt(); 
		int[] a = new int[size];
		
		System.out.println("Enter Array Values : "); 
		for(int i = 0; i<a.length; i++) {
			a[i] = sc.nextInt(); 
		}
			
	    System.out.println("Prime Numbers From Given Array is : ");  
	    for(int i = 0; i<a.length; i++) {
	    	if(isPrime(a[i])) {
	    		System.out.print(a[i]+" ");
	    	}
	    }	

	} 
	
	static boolean isPrime(int n) {
		
		int factorCount = 0;
		
		for(int i = 2 ; i<=n; i++) {
			if(n%i==0) {
				factorCount++;
			}
		} 
		
		if(factorCount == 1) {
			return true;
		} 
		return false; 
	}

}
