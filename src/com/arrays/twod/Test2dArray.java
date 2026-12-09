package com.arrays.twod;

public class Test2dArray {

	public static void main(String[] args) {
       
		int[][] arr = new int[2][3]; 
		
		System.out.println(arr.length); 
		System.out.println(arr[0].length);
		
		arr[0][0] = 2;
		arr[0][1] = 5; 
		arr[0][2] = 1;
		
		arr[1][0] = 6;
		arr[1][1] = 9; 
		arr[1][1] = 5; 
		
		
		for(int i = 0; i<arr.length; i++) {
			for(int j = 0; j<arr[i].length ; j++) {
				System.out.print(arr[i][j]+ " | "); 
				
			} 
			System.out.println();
		}
		
		
		
		
		
	}

}
