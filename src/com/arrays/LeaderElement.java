package com.arrays;

public class LeaderElement {

	public static void main(String[] args) {
          
		int arr[] = {12, 3, 7,9,6,3,1};
		
		System.out.println("Leader elements : "); 
		
		for(int i =0 ; i<arr.length; i++) { 
			
			boolean leader = true; 
			
			for(int j = i+1; j<arr.length; j++) {
				
				if(arr[i] < arr[j]) {
					leader = false;
					break;
				}
			} 
			
			if(leader){
				System.out.print(arr[i]+" ");
			}
		}
	}

}
