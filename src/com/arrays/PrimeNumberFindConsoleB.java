package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class PrimeNumberFindConsoleB {

	public static void main(String[] args) {
        
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Array Size : "); 
		int size = sc.nextInt();
		
		int[] a = new int[size]; 
		
		System.out.println("Enter Array Values : "); 
		
		for(int i =0; i<size ; i++) {
			a[i] = sc.nextInt();
		}
		
		System.out.println("Prime Numbers From Given Array : "); 
	
		for(int i = 0; i<a.length; i++) {
			if(isPrime(a[i])) {
				System.out.println(a[i]);
			}
		}
		
	} 
	
	static boolean isPrime(int n) {
		boolean status = true; 
		
		if( n==0 || n==1 ) {
			return false;
		} 
		
		for(int i = 2; i<=n/2; i++) {
			if(n%i == 0) { 
				status = false; 
				break;
			}
		} 
		return status;
	}

}
