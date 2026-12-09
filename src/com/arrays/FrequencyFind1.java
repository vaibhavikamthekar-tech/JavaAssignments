package com.arrays;

public class FrequencyFind1 {

	public static void main(String[] args) {
      
		int[] arr = {1,4,3,2,4,2,6,4,5,4,2,1,3,4};
		boolean[] a = new boolean[arr.length];  
		
		for(int i =0; i<arr.length; i++) { 
			
			int count = 1; 
			
			if(a[i]) {
				continue;
			} 
			
			boolean check = false; 
			
			for(int j =i+1; j<arr.length; j++) {
				if(arr[i] == arr[j] ) {
					a[j] = true;
					check = true; 
					count++;
				} 
				
			} 
			
			if(check) {
				System.out.println(arr[i]+" : "+count);
			}
		}
		
		
	}

}
