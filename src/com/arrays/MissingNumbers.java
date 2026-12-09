package com.arrays;

public class MissingNumbers {

	public static void main(String[] args) {

		int[] arr = { 1, 3, 4, 5, 7, 9 };

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i + 1] - arr[i] != 1) {
				System.out.println(arr[i] + 1);
			}

		}

	}

} 

class MissingNumbers1{ 
	 
	public static void main(String[] args) {

		int[] arr1 = { 1, 4, 4, 5, 9, 11 };

		for (int i = 0; i < arr1.length - 1; i++) {

			int start = arr1[i];
			int end = arr1[i+1]; 
			
			
			if(start == end){
				continue;
			} 
			for(int j = start+1; j<end; j++) {
				System.out.println(j);
			}

		}

	}
	
	
}
