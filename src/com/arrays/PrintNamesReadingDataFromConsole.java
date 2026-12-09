package com.arrays;

import java.util.Arrays;
import java.util.Scanner;

public class PrintNamesReadingDataFromConsole {

	public static void main(String[] args) {
       
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Array Size : "); 
		int size = sc.nextInt();
		String[] names = new String[size]; 
		
		System.out.println("Enter Names : ");  
		for(int i = 0; i<names.length; i++) {
			names[i] = sc.next();
		} 
		
		System.out.println(Arrays.toString(names)); 
		
		//Using For Each Loop
		for(String name : names) {
			if(name.toLowerCase().startsWith("c")) {
				System.out.print(name +" ");
			}
		}  
		
		System.out.println();
		
		//Using For Loop 
		for(int i = 0; i<names.length; i++) {
			if(names[i].startsWith("P")) {
				System.out.print(names[i]+" ");
				
			}
		}
		
		
	}

}
