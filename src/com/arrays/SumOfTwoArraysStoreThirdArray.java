package com.arrays;

import java.util.Arrays;

public class SumOfTwoArraysStoreThirdArray {

	public static void main(String[] args) {
       
		int[] a = {1,2,3,4} ;
		
		int[] b = {5,6,7,8} ;
		
		int[] c = new int [a.length] ;
		
		for(int i = 0; i<c.length; i++) {
			
			c[i] = a[i]+b[i];
		}  
		
		System.out.println(Arrays.toString(c));
		
	}

}
