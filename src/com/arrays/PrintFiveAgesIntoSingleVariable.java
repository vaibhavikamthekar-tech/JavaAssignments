package com.arrays;

import java.util.Arrays;

public class PrintFiveAgesIntoSingleVariable {

	public static void main(String[] args) {
       
		int[] ages; 
		
		ages = new int[5];
		
		ages[0] = 12;
		ages[1] = 24;
		ages[2] = 30;
		ages[3] = 30;
		ages[4] = 40;
		
		for(int i =0; i<ages.length;i++) {
			System.out.print(ages[i]+" ");
		}
		System.out.println(); 
		
		System.out.print(Arrays.toString(ages));
	}

}
