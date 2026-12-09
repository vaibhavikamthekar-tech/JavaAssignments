package com.arrays;

public class SumOfNextAndPreviousElementPrint {

	public static void main(String[] args) {
		
		int[] a = {1, 2, 4, 6, 8 , 9}; 
		int[] temp = new int[a.length];
		
		
		for(int i = 0; i<a.length; i++) {
			
		   if(i == 0)	{
			   temp[i] = a[i+1];
		   } 
		   else if(i == a.length-1) {
			   temp[i] = a[i-1];
		   } 
		   else {
			   temp[i] = a[i-1] + a[i+1];
		   }

	     } 
		
		for(int i = 0; i<temp.length; i++) {
			System.out.print(temp[i] + " ");
		}
		
	}

}
