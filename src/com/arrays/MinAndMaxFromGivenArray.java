package com.arrays;

public class MinAndMaxFromGivenArray {

	public static void main(String[] args) {
       
		int[] arr = {90,76,56,46,23,78,87};
		
		int min = arr[0]; 
		int max = arr[0];  
		int smax = arr[0];
		
		for(int i = 0; i<arr.length; i++) { 
			
			if(arr[i]<min) { 
				min=arr[i]; 
			} 
			else if(arr[i]>max) { 
			   
				max = arr[i];
			} 
		
		}  
		
		
		
		System.out.println("min : "+min); 
		System.out.println("max : "+max);
	}

}
