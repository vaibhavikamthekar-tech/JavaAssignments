package com.arrays;

public class SumNextAndPrevious {

	public static void main(String[] args) {
		
		int[] arr = {1,3,4,5,6,7,8,8}; 
		int[] temp = new int[arr.length];
		
		for(int i =0; i<arr.length; i++) {
			
			if(i==0) {
			   temp[i] = arr[i+1];
			} 
			else if(i == arr.length - 1) {
				temp[i] = arr[i-1];
			} 
			else {
				temp[i] = arr[i-1] + arr[i+1];
			}
				
			
		} 
		
		for(int i = 0 ; i<temp.length; i++) {
			System.out.println(temp[i]);
		}

	}

}
