package com.arrays;

public class MissingNumbers123 {

	public static void main(String[] args) {
      
		int[] n = {1,4,7,9};
		
		for(int i = 0; i<n.length -1; i++) {
			
			int start = n[i];
			int end = n[i+1];
			
			if(start == end ) {
				continue;
			}
			for(int j = start+1 ; j<end; j++) {
				System.out.println(j+" ");
			}
		}
	}

}
