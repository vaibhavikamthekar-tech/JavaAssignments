package com.arrays.threed;

public class ThreeDArray {

	public static void main(String[] args) {
        
		int[][][] arr ={ {{1,2,3,4},{5,6,7},{8,9}},
				        {{11,21,23,45},{12,12,34}}, 
				        {{2,3,5,32,34},{23},{2,3}} }; 
		
		System.out.println(arr); 
		System.out.println();
		
		//using for loop
		for(int i=0; i < arr.length; i++) { 
			for(int j =0; j<arr[i].length; j++) {
				for(int k = 0; k<arr[i][j].length; k++) {
					
					System.out.print(arr[i][j][k]+" ");
				} 
				System.out.println();
			} 
			System.out.println();
			
		} 
		System.out.println("*************************************************************");
		
		//using for each loop 
		for(int[][] a2 : arr) {
			for(int[] a1 : a2) {
				for(int a : a1 ) {
					System.out.print(a+" ");
				} 
				System.out.println();
			} 
			System.out.println();
		}
	                     
	}

}
