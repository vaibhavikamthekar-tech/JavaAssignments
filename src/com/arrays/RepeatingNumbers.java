package com.arrays;
//This Program not print sequential Repeating Numbers
public class RepeatingNumbers {

	public static void main(String[] args) {
       
		int[] arr = {10,10,10,20,30,40,60,20,40,40,40,10,10};
		
		
		
		for(int i = 0; i<arr.length; i++) { 
			
			int count = 0;
			 
			for(int j=i+1 ; j<arr.length; j++) { 
				
				if(arr[i] == arr[j]) {
					count++;
				}
				
				
			} 
			if(count == 1) {
				System.out.println(arr[i]);
			}
		}
	}

}
