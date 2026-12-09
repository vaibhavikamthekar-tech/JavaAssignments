package com.arrays;

public class MinAndMax {

	public static void main(String[] args) {
      
		int[] arr = {90, 20, 30, 40, 5};
		
//		int min = Integer.MIN_VALUE; 
//		int max = Integer.MIN_VALUE;  
//		
		int min = arr[0];
		int max = arr[0];
		
		for(int i = 1; i<arr.length; i++) {
			if(arr[i] < min) {
				min = arr[i];
			} 
			else if(arr[i]> max) {
				max = arr[i];
			}
		}  
		
		System.out.println("Min Value : "+min); 
		System.out.println("Max Value : "+max);
		System.out.println();
		//Using for each 
		for(int a : arr) {
			if(a < min ) {
				min = a;
			} 
			else if(a > max) {
				max = a;
			}
		}
		System.out.println("Min Value : "+min); 
		System.out.println("Max Value : "+max);
		
	}

}
