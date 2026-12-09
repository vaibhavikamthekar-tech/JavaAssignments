package com.arrays;

public class LeaderElement1 {

	public static void main(String[] args) { 
		
		int[] n = {12,3,6,4,3,5,8,6};
		
		for(int i = 0; i<n.length; i++ ) {
			
			boolean leader = true; 
			
			for(int j = i+1; j<n.length; j++) {
				
				if(n[i] < n[j]) {
					leader = false; 
					break;
				}
			} 
			if(leader) {
				System.out.print(n[i]+" ");
			}
		}
	}

}
