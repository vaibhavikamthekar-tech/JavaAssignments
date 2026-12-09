package com.arrays;

//Sequential Repeating Number
public class RepeatingNumbers1 {

	public static void main(String[] args) {
		 
		
		int[] a = {40, 10, 10, 40,20,60,60,10,20,50,70};
		boolean[] b = new boolean[a.length]; 
		
		System.out.println("Sequentially Repeating Numbers Are : ");
		for(int i =0; i<a.length; i++) {
			
			if(b[i]) {
				continue;
			} 
			
			boolean check = false;
			
			for(int j = i+1 ; j<a.length; j++) {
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
