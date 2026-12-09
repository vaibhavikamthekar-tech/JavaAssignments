package com.arrays;

import java.util.Arrays;

public class SelectionSorting {

	public static void main(String[] args) {
       
		int[] arr = { 10,3,8,6,5,4,3,2,1};
		
		
		System.out.println("Befor Sorting : "); 
		System.out.println(Arrays.toString(arr));
	   
		int temp = 0; 
		
		for(int i = 0; i<arr.length-1; i++) { 
			
			int minIndex = i; 
			
			for(int j = i+1; j<arr.length; j++) {
				if(arr[j]<arr[minIndex]) {
					minIndex = j;
				}
			} 
			
			 temp = arr[i]; 
			 arr[i] = arr[minIndex]; 
			 arr[minIndex] = temp;
		} 
		
		System.out.println("After Sorting : "); 
		System.out.println(Arrays.toString(arr));
		
	}

}
