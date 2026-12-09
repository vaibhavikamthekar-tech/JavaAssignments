package com.arrays;

public class TestArrays1 {

	public static void main(String[] args) {
       
		//Declaration
		int[] ages; 
		
		//Creation   
		//Runtime Exception : Negative Size Exception
		//ages = new int[-10];  
		
		ages = new int[1000];
		
		//Initialization  
		ages[0] = 1;
		ages[1] = 2; 
		ages[2] = 3; 
		ages[3] = 4; 
		ages[4] = 5; 
		ages[5] = 6; 
		ages[6] = 7; 
		ages[7] = 8; 
		ages[8] = 9; 
		ages[9] = 10;
		
		
		//Representation 
		for(int i = 0; i<ages.length; i++) {
			System.out.println(ages[i]);
		}
		
		
	}

}
