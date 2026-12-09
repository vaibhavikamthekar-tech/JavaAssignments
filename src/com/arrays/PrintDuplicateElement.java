package com.arrays;

public class PrintDuplicateElement {

	public static void main(String[] args) {
      
		int[] arr = {1,3,2,4,3,2,1,5,8};
		
		for(int i = 0; i<arr.length; i++) { 
			boolean status = false;
			for(int j = i+1; j<arr.length; j++) {
				if(arr[i] == arr[j]) { 
					status = true;
				}
			} 
			
			if(status) {
				System.out.println(arr[i]);
			}
		}
	}

}
