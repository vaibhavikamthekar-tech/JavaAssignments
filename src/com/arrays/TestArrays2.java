package com.arrays;
//WAP to print 10 names using Array and Print the Names whose Names Starts from S 
public class TestArrays2 {

	public static void main(String[] args) {
       
		String[] names = new String[10] ;
		
		
		names[0] = "Priya";
		names[1] = "Chaya";
		names[2] = "Chitra";
		names[3] = "Kavya";
		names[4] = "Sneha"; 
		names[5] = "Cinnu"; 
		names[6] = "Suvi"; 
		names[7] = "Preeti";  
		names[8] = "Survi"; 
		names[9] = "Shravani";
		
		
		for(int i = 0; i<names.length;i++) {
			System.out.println(names[i]);
		}
		System.out.println(); 
		
		for(int i = 0; i<names.length; i++) {
			if(names[i].toLowerCase().startsWith("s")) {
				System.out.println(names[i]);
			}
		} 
		
		System.out.println();
		for(String name : names) {
			if(name.startsWith("S")) {
				System.out.println(name);
			}
		}	
		
	}

}
