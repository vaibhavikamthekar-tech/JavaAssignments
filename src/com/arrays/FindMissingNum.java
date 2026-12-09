package com.arrays;

public class FindMissingNum {

	public static void main(String[] args) {
        
		int[] a = {1,3,5,7,9};
		
		for(int i = 0; i<a.length -1; i++) {
			if(a[i+1] - a[i]  != 1) {
				System.out.println(a[i] +1);
			}
		}
	}

}
