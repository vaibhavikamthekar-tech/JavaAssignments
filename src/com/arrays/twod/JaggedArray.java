package com.arrays.twod;

public class JaggedArray {

	public static void main(String[] args) {
		
		int[][] arr = new int[3][];
		
		arr[0] = new int[2];
		arr[1] = new int[3];
		arr[2] = new int[4];
		
		arr[0][0] = 123;
		arr[0][1] = 165; 
		
		arr[1][0] = 123; 
		arr[1][1] = 123; 
		arr[1][2] = 123; 
		
		arr[2][0] = 123; 
		arr[2][1] = 123; 
		arr[2][2] = 123; 
		arr[2][3] = 123; 
		
		
		//Using for loop
		for(int i = 0; i<arr.length; i++) {
			for(int j =0; j<arr[i].length; j++) {
				System.out.print(arr[i][j]+" ");
			} 
			System.out.println();
		} 
		
		System.out.println();
		//using for each loop
		for(int[] a1 : arr) {
			for(int a : a1) {
				System.out.print(a+" ");
			} 
			System.out.println();
		}
		

	}

}
