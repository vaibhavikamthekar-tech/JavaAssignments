package com.arrays;

public class MinAndMaxFind {

	public static void main(String[] args) {
       
		int[] arr = {10,23,76,99,67,65};
		
		int min = arr[0];
		int max = arr[0];
		
		//Using For Loop
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] < min) {
				min = arr[i];
			} else if(arr[i] > max) {
				max = arr[i];
			}
		}   
		
		System.out.println("Minimum Number From an Array : "+min); 
		System.out.println("Maximum Number From an Array : "+max);
		
		
		int[] arr1 = {1, 2 ,3, 4 ,5}; 
		
		int min1 = arr1[0];
		int max1 = arr1[0]; 
		
		//Using For each loop 
		for(int a : arr1) {
			if(a < min1) {
				min1 = a;
			} else if(a > max1){
				max1 = a;
			} 
		}
		
		System.out.println();
		System.out.println("Minimum Number From an Array using for each : "+min1); 
		System.out.println("Maximum Number From an Array using for each : "+max1);
		
		
	}

}
