package com.arrays;

public class DuplicateRemove {

	public static void main(String[] args) {
        
		int[] arr = {1,2,3,1,2,3,3,4,5}; 
		
		for(int i = 0; i<arr.length; i++) {
			boolean status = true;
			
			for(int j=0; j<i; j++) {
				if(arr[i]== arr[j]) {
					status = false; 
					break;
				}
			} 
			
			if(status){
				System.out.print(arr[i]+" ");
			}
		}
	}

}
