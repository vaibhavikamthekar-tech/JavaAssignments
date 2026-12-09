package com.arrays;

public class PrintRepeatingNumber {

	public static void main(String[] args) {
       
		int[] a = {5,5,3,6,8,3,5,7};
		boolean[] b = new boolean[a.length];
		
		for(int i =0; i<a.length; i++) {
			
			
			if(b[i]) {
				continue;
			}   
			
			boolean check = false;
			
			for(int j = i+1; j<a.length; j++ ) {
				if(a[i] == a[j]) {
					b[j] = true; 
					check = true;
				}
			} 
			
			if(check) {
				System.out.println(a[i]);
			}
		}
	}

}
