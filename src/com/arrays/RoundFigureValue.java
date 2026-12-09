package com.arrays;

public class RoundFigureValue {

	public static void main(String[] args) {
		
		int arr[] = {36,45,78,66,99};
		
		for(int i = 0; i<arr.length; i++) { 
			 int r = arr[i]%10; 
			 
				if(r <= 5) {
				 arr[i] = arr[i]-r; 
				} 
				
				else if(r > 5) {
				 int b =  10-r; 
				  arr[i] = arr[i] + b;
				}
			
			
			System.out.println(arr[i]);
		} 
		
		

	}

}
