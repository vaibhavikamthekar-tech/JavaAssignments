package com.arrays;

public class TestArray3 {

	public static void main(String[] args) {
      
		float[] a;
		
		a = new float[5]; 
		
		a[0] = 2.2f; 
		a[1] = 3.6f; 
		a[2] = 6.7f; 
		a[3] = 7.10f;
		a[4] = 1.234f;  
		
		for(int f = 0;f<a.length; f++ ) {
			System.out.println(a[f]);
		}
		
	}

}
