package com.arrays.twod;

public class Test2DArray1 {

	public static void main(String[] args) {
     
		int[][] numbers = {{1,2} , {4,2,1,3} , {3} ,{8,6,4}};
		
		System.out.println("Print using for loop ");
		for(int i =0; i<numbers.length; i++) {
			for(int j = 0; j<numbers[i].length; j++) {
				System.out.print(numbers[i][j]+" ");
			} 
			System.out.println();
		} 
		
		System.out.println();
		
		System.out.println("Print Using for each loop ");
		for(int[] num : numbers) {
			for(int n : num) {
				System.out.print(n+" ");
			} 
			System.out.println();
		}
	}

}
