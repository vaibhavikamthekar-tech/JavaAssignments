package com.arrays;

import java.util.Arrays;

public class PrintNames {

	public static void main(String[] args) {
      
		String[] names = new String[6]; 
		
		names[1] = "Payal"; 
		names[2] = "Saysha"; 
		names[0] = "Kavya"; 
		names[4] = "Jaya"; 
		names[3] = "Divya";  
		names[5] = "Siya";
		
		for(int i =0 ; i<names.length; i++) {
			System.out.print(names[i]+" ");
		}  
		System.out.println();
		for(String name : names) { 
			if(name.toLowerCase().startsWith("s")) {
				System.out.print(name +" ");
			}
		}
		System.out.println();  
		System.out.println(Arrays.toString(names));
		
	}

}
