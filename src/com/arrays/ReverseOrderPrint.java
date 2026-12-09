package com.arrays;

public class ReverseOrderPrint {

	public static void main(String[] args) {
       
		int[] arr = {20,20,22,30,40,50};
		
		for(int i = arr.length-1; i>=0; i--) {
			System.out.print(arr[i]+" ");
		}
	}

}
