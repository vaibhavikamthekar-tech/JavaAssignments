package com.arrays.twod;

import java.util.Arrays;

public class Test2D {

	public static void main(String[] args) {

		int[][] arr = { { 1, 2 }, { 3, 4 } };
		int[][] a = new int[2][2];

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				a[j][i] = arr[i][j]; // a[0][0]=1;
				
				
				// a[1][0] =arr[0][1]=  2        
			}
		}
		System.out.println(Arrays.deepToString(a));
	}
}
