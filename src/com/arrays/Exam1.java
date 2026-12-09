package com.arrays;

public class Exam1 {

	public static void main(String[] args) {
       
		int[] arr = {1, 2, 3, 4};
		
		int temp = arr[arr[0]];
		arr[arr[0]] = arr[0];
		arr[0] = temp; 
		for(int i = 0; i<arr.length; i++) {
			System.out.println(arr[i] + " ");
		}
	}

}
