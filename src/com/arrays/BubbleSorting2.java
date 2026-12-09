package com.arrays;

import java.util.Arrays;

public class BubbleSorting2 {

	public static void main(String[] args) {
       
		int[] arr = {6,5,4,32,233,4,5};
		
		int temp = 0;  
		int count = 0;
		int count1 = 0;
		
		for(int i = 0; i<arr.length-1; i++) { 
			count++;
			for(int j = 0; j<arr.length-1-i; j++) {
				
				if(arr[j]>arr[j+1]) {
					temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;  
					
				}  
				count1++;
			} 
			
		} 
		System.out.println("count : "+count); 
		System.out.println("count1 : "+count1);
		System.out.println(Arrays.toString(arr));
	}  

}
